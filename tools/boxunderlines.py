"""Turn the red underlines in Lab 10 screenshots into red rectangles around the underlined text.
usage: boxunderlines.py in.png out.png
"""
import sys
from PIL import Image, ImageDraw


def is_red(p):
    r, g, b = p[:3]
    return r > 170 and g < 80 and b < 80


def main(src, dst):
    img = Image.open(src).convert("RGB")
    w, h = img.size
    px = img.load()
    # horizontal red runs of at least 25 px
    segs = []
    for y in range(h):
        x = 0
        while x < w:
            if is_red(px[x, y]):
                s = x
                while x < w and is_red(px[x, y]):
                    x += 1
                if x - s >= 25:
                    segs.append([s, y, x - 1, y])
            else:
                x += 1
    # merge segments on adjacent rows with overlapping x
    lines = []
    for s in segs:
        for l in lines:
            if abs(s[1] - l[3]) <= 2 and s[0] <= l[2] and s[2] >= l[0]:
                l[0] = min(l[0], s[0]); l[2] = max(l[2], s[2]); l[3] = max(l[3], s[1])
                break
        else:
            lines.append(list(s))
    draw = ImageDraw.Draw(img)
    gray = img.convert("L").load()
    for x1, y1, x2, y2 in lines:
        # walk upward to find the top of the text above the underline
        def row_has_ink(y):
            vals = [gray[x, y] for x in range(x1, x2 + 1)]
            vals_sorted = sorted(vals)
            bg = vals_sorted[len(vals_sorted) // 2]
            return sum(1 for v in vals if abs(v - bg) > 60) >= 2
        y = y1 - 1
        while y > 0 and not row_has_ink(y) and y1 - y < 8:
            y -= 1
        seen = False
        top = y
        while y > 0 and y1 - y < max(60, h // 12):
            if row_has_ink(y):
                seen = True
                top = y
            elif seen:
                break
            y -= 1
        pad = max(3, w // 400)
        lw = max(2, w // 600)
        for k in range(lw):
            draw.rectangle([x1 - pad - k, top - pad - k, x2 + pad + k, y2 + pad + k], outline=(255, 0, 0))
    img.save(dst)
    print(dst, img.size, "boxes:", len(lines))


if __name__ == "__main__":
    main(sys.argv[1], sys.argv[2])
