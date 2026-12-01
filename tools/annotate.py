"""Draw red rectangles around console text lines in a full-screen screenshot.

usage: annotate.py in.png out.png [--list] GROUP [GROUP ...]
GROUP = "a-b" or "a" : indices of non-empty text lines (0-based, top to bottom)
        optional ":c1-c2" restricts the box to character columns c1..c2
--list prints detected lines (y range, x range) so groups can be chosen.
"""
import sys
from PIL import Image, ImageDraw

TOP, BOTTOM = 36, 1004          # console client area (below title bar, above taskbar)
RIGHT = 1890                    # left of scrollbar


def detect_lines(img):
    px = img.convert("L").load()
    w, h = img.size
    rows = []
    for y in range(TOP, BOTTOM):
        bright = [x for x in range(0, RIGHT) if px[x, y] > 110]
        rows.append((y, bright))
    lines, cur = [], None
    for y, bright in rows:
        if bright:
            if cur is None:
                cur = [y, y, min(bright), max(bright)]
            else:
                cur[1] = y
                cur[2] = min(cur[2], min(bright))
                cur[3] = max(cur[3], max(bright))
        elif cur is not None:
            lines.append(cur)
            cur = None
    if cur:
        lines.append(cur)
    # merge fragments closer than 4px (e.g. underscores / dots)
    merged = []
    for l in lines:
        if merged and l[0] - merged[-1][1] <= 3:
            m = merged[-1]
            merged[-1] = [m[0], l[1], min(m[2], l[2]), max(m[3], l[3])]
        else:
            merged.append(l)
    return [l for l in merged if l[1] - l[0] >= 6]


def main():
    args = sys.argv[1:]
    src, dst = args[0], args[1]
    groups = args[2:]
    img = Image.open(src).convert("RGB")
    lines = detect_lines(img)
    if "--list" in groups:
        for i, l in enumerate(lines):
            print(i, l)
        return
    pitch = None
    if len(lines) > 1:
        pitch = min(b[0] - a[0] for a, b in zip(lines, lines[1:]))
    draw = ImageDraw.Draw(img)
    charw = 8.8
    for g in groups:
        if g.startswith("R:"):
            x1, y1, x2, y2 = map(int, g[2:].split(","))
            for k in range(4):
                draw.rectangle([x1 - k, y1 - k, x2 + k, y2 + k], outline=(255, 0, 0))
            continue
        cols = None
        if ":" in g:
            g, c = g.split(":")
            c1, c2 = c.split("-")
            cols = (int(c1), int(c2))
        a, _, b = g.partition("-")
        a = int(a)
        b = int(b) if b else a
        sel = lines[a:b + 1]
        y1 = min(l[0] for l in sel) - 7
        y2 = max(l[1] for l in sel) + 7
        x1 = min(l[2] for l in sel) - 6
        x2 = max(l[3] for l in sel) + 8
        if cols:
            x1 = int(cols[0] * charw) - 4
            x2 = int((cols[1] + 1) * charw) + 6
        x1 = max(x1, 2)
        for k in range(4):
            draw.rectangle([x1 - k, y1 - k, x2 + k, y2 + k], outline=(255, 0, 0))
    img.save(dst)
    print("annotated", dst, "lines:", len(lines))


if __name__ == "__main__":
    main()
