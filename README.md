# PDC Lab Assignment 3 – MPJ Express (247198)

Parallel and Distributed Computing Lab (CS-426L), Air University Kharian – Assignment 3.


## Repository link

https://github.com/<your-github-username>/247198-PDC-Assignment3

## Questions

| Question | Topic | Folder | Notes |
|---|---|---|---|
| Q1 | Eclipse debugger plugin, multicore and remote debugging | `Q1_EclipseDebugger/` | [docs/Q1_Eclipse_Debugger.md](docs/Q1_Eclipse_Debugger.md) |
| Q2 | niodev / hybdev / native devices, daemons, JVM args, logging | `Q2_ClusterDevices/` | [docs/Q2_Cluster_Devices.md](docs/Q2_Cluster_Devices.md) |
| Q3 | MPI life cycle, communicators, Ping-Pong | `Q3_PingPong/` | [docs/Q3_PingPong.md](docs/Q3_PingPong.md) |
| Q4 | Scatter and Gather | `Q4_ScatterGather/` | [docs/Q4_Scatter_Gather.md](docs/Q4_Scatter_Gather.md) |

## Folder structure

```
Q1_EclipseDebugger/      HelloWorld, DebugDemo, mpj-debug.conf
Q2_ClusterDevices/       DeviceInfo, machines file
Q3_PingPong/             PingPong (point-to-point)
Q4_ScatterGather/        ScatterGather (collective)
scripts/                 .bat files used for every command-prompt step
eclipse-launch-configs/  MPJExpress Application / Remote MPJExpress Application configs
screenshots/raw/         full-screen captures
screenshots/annotated/   the same captures with key evidence boxed in red
screenshots/lab10/       Lab 10 captures reused for Q1
docs/                    explanation of every question
report/                  final Word report
tools/                   annotation helpers
```

## Environment

- Windows 11, Temurin JDK 21, Eclipse IDE for Java Developers 2020-06
- MPJ Express 0.44 at `C:\MPJLab\MPJ\mpj-v0_44` (MPJ_HOME)
- MPJ Express Debugger plugin 1.0.0

## How to run

From the command prompt (multicore):

```
set MPJ_HOME=C:\MPJLab\MPJ\mpj-v0_44
set PATH=%MPJ_HOME%\bin;%PATH%
cd Q3_PingPong
javac -cp .;%MPJ_HOME%\lib\mpj.jar PingPong.java
mpjrun.bat -np 2 PingPong
```

Cluster devices (daemon required):

```
mpjdaemon.bat -boot
mpjrun.bat -np 2 -dev niodev DeviceInfo
mpjrun.bat -np 4 -dev hybdev DeviceInfo
mpjdaemon.bat -halt
```

In Eclipse: Run > Run Configurations > MPJExpress Application, set np, dev = multicore and MPJ_HOME, then Run.

## Results

- Ping-Pong: the counter travels 0 -> 1 -> ... -> 10 between rank 0 and rank 1, then both ranks finalize.
- Scatter/Gather: root scatters 1..16 in blocks of 4, each rank doubles its block, root gathers `[2, 4, ..., 32]`.
- Debugging: four MPJ threads suspended at the breakpoint, stepped with F5/F6/F7 and resumed to `Sum of squares = 14`.

