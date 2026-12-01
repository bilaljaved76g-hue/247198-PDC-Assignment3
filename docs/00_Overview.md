# Assignment 3: MPJ Express – Eclipse Debugging, Cluster Devices and MPI Communication

## GitHub Repository

**Repository link:** https://github.com/bilaljaved76g-hue/247198-PDC-Assignment3

The repository contains every program, run script, Eclipse launch configuration, raw and annotated screenshot and this report, pushed with more than 100 readable commit messages.

**Git Repository: Remote, Commit Count and History**

*Now we perform:* Displayed the GitHub remote, the total number of commits and the latest commit messages of the assignment repository.  
*Important (boxed in red):* The origin URL on GitHub, the commit count (more than 100) and the readable commit messages.

![Git Repository: Remote, Commit Count and History](../screenshots/annotated/q0_git.png)

## Objective

To set up and debug parallel Java programs in the Eclipse IDE with the MPJ Express Debugger plugin, to configure and administer the MPJ Express cluster devices (niodev, hybdev and native) and daemons, and to implement point-to-point (Ping-Pong) and collective (Scatter/Gather) message passing with MPJ Express.

## Software and Environment Used

| Component | Details |
|---|---|
| Operating system | Windows 11 Pro (64-bit) |
| Java | Eclipse Adoptium (Temurin) OpenJDK 21.0.13 |
| Eclipse IDE | Eclipse IDE for Java Developers 2020-06, C:\MPJLab\Eclipse\eclipse |
| MPJ Express | Version 0.44, MPJ_HOME = C:\MPJLab\MPJ\mpj-v0_44 |
| MPJ Express Debugger | Plugin 1.0.0 (MPJ_Express_Debugger_1.0.0.jar) |
| Eclipse project | 247198JAVA (HelloWorld, DebugDemo, DeviceInfo, PingPong, ScatterGather) |
| Assignment folder | C:\MPJLab\247198-PDC-Assignment3 |

## Tasks Performed

1. Question 1: Installed the debugger plugin, created the Eclipse project, configured a multicore run configuration and debugged four MPJ processes with Step Into, Step Over and Step Return.
2. Question 2: Compared niodev, hybdev and native, documented the Visual Studio build of nativempjdev.dll, wrote the machines file, managed daemons, passed JVM/application arguments and enabled logging.
3. Question 3: Explained the MPI life cycle, core routines and communicators, and ran a two-process Ping-Pong program in Eclipse.
4. Question 4: Explained Scatter and Gather with all nine parameters and ran a four-process Scatter/Gather program in Eclipse.

> **Note:** In every screenshot the key evidence is marked with a red rectangle. All screenshots are uncropped full-screen captures.

