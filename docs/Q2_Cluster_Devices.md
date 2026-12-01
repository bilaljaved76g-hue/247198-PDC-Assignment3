# Question 2: Cluster Execution, Device Drivers, Native Compilation and Daemon Administration

## 2.1 Comparison of the MPJ Express Communication Devices

| Device | Operational mechanism | Typical use |
|---|---|---|
| niodev | Pure Java New I/O (non-blocking SocketChannels over TCP/Ethernet). One JVM per process; processes are started on the nodes by MPJ daemons. Small messages use the eager protocol, large ones (above the 128 KB protocol switch limit) use rendezvous. | Clusters or networks of PCs connected by Ethernet. |
| hybdev | Hybrid device: ranks on the same node are threads that talk through the shared-memory multicore device (smpdev); ranks on different nodes communicate through niodev. Needs the daemons like niodev. | Clusters of multicore nodes – avoids network traffic inside a node. |
| native | A thin JNI layer (nativempjdev.dll) forwards MPJ calls to a native MPI library such as MS-MPI. mpjrun.bat detects -dev native and starts the job with mpiexec; collectives and interconnect support come from the native MPI. | Systems with a tuned MPI library or special interconnects. |
| multicore | All ranks are threads in one JVM using shared memory; no daemons are needed. | Laptops/desktops and development. |

**Machines File and Booting the MPJ Daemon**

*Now we perform:* Displayed the machines file (localhost) and started the daemon with mpjdaemon.bat -boot, then checked its status.  
*Important (boxed in red):* The machines entry, "MPJ Daemon started successfully" and "MPJ Daemon is running".

![Machines File and Booting the MPJ Daemon](../screenshots/annotated/q2_daemon_boot.png)

**Running in the Cluster Configuration with niodev**

*Now we perform:* Compiled DeviceInfo and ran it with two processes on the niodev device; the daemon started each process.  
*Important (boxed in red):* The mpjrun command with -dev niodev, the cluster banner and the correct Allreduce result.

![Running in the Cluster Configuration with niodev](../screenshots/annotated/q2_niodev.png)

**Running in the Hybrid Configuration with hybdev**

*Now we perform:* Ran DeviceInfo with four processes on hybdev; local ranks use shared memory and remote ranks use niodev.  
*Important (boxed in red):* The hybdev banner, all four ranks and the Allreduce sum 6.

![Running in the Hybrid Configuration with hybdev](../screenshots/annotated/q2_hybdev.png)

## 2.2 Compiling the Native JNI Wrapper (nativempjdev.dll) in Visual Studio

The native device needs a dynamic library that connects MPJ Express to the native MPI. The mandatory Visual Studio steps (Lab 11 manual, Section 2.5.4) are:

1. File → New → Project → Visual C++ → Win32 Project named nativempjdev.
2. Next → Application type = DLL and tick Empty project → Finish.
3. Project Properties → C/C++ → General → Additional Include Directories: the JDK include and include\win32 folders and the MS-MPI Inc and Inc\amd64 folders.
4. Linker → General → Additional Library Directories: the MS-MPI Lib\amd64 folder (use the x64 platform to match the 64-bit JVM).
5. Linker → Input → Additional Dependencies: add msmpi.lib.
6. Header Files → Add → Existing Item: the seven *.h files from %MPJ_HOME%\src\mpjdev\natmpjdev\lib.
7. Source Files → Add → Existing Item: the six *.c files from the same folder (Comm, Group, Intercomm, Intracomm, NativeRecvRequest, NativeSendRequest).
8. Right-click the project → Build. Copy nativempjdev.dll from x64\Release into %MPJ_HOME%\lib.
9. Run with mpjrun.bat -np 2 -dev native HelloWorld, or directly: mpiexec -np 2 java -cp "%MPJ_HOME%\lib\mpj.jar;." -Djava.library.path="%MPJ_HOME%\lib" HelloWorld 0 0 native.

**Status on this machine:** MS-MPI and the Visual Studio C++ (Win32/DLL) workload are not installed, so the DLL could not be built here. The screenshot confirms the JNI sources that are added to the project and shows that mpiexec and nativempjdev.dll are not present yet.

**Native Device Sources and Prerequisite Check**

*Now we perform:* Listed the native JNI sources and checked for mpiexec, the MS-MPI folder and nativempjdev.dll.  
*Important (boxed in red):* The .c/.h files to add in Visual Studio, and the missing MS-MPI/mpiexec and DLL.

![Native Device Sources and Prerequisite Check](../screenshots/annotated/q2_native.png)

## 2.3 The Cluster Machines File

The machines file is a plain-text file named machines in the working directory (mpj-user). It lists one machine per line as a host name, fully qualified name, IP address or alias. mpjrun, mpjboot, mpjhalt, mpjstatus, mpjclean and mpjinfo read it to know which nodes to contact; ranks are placed on the listed machines in order. Example:

```
compute-0-2
compute-0-5
192.168.1.12
```

For this single-PC test cluster the file contains one line: localhost.

## 2.4 Managing Daemons Across Compute Nodes

| Command | Purpose |
|---|---|
| mpjboot machines | Boot MPJ Express daemons on every node listed in the machines file. |
| mpjstatus machines | Show whether the daemon is running (with its process id) on each node. |
| mpjclean machines | Kill all Java processes on the nodes (cleans orphan MPJ processes). |
| mpjinfo machines | List the Java processes on each node. |
| mpjhalt machines | Stop the daemons on every node. |
| mpjdaemon -boot\|-halt\|-status\|-clean\|-info host1 host2 | Same operations on named hosts without a machines file (default: localhost). |
| mpjdaemon.bat -boot\|-halt\|-status | Windows version; works on localhost only. |

**Daemon Administration Scripts and Halting the Daemon**

*Now we perform:* Displayed the mpjclean and mpjstatus scripts (they call daemonmanager.jar) and halted the Windows daemon.  
*Important (boxed in red):* The -clean / -status calls, "MPJ Daemon stopped" and "MPJ Daemon is not running".

![Daemon Administration Scripts and Halting the Daemon](../screenshots/annotated/q2_daemon_halt.png)

## 2.5 JVM Memory Parameters and Application Arguments

- **JVM options:** written before the class name in mpjrun, e.g. mpjrun.bat -np 2 -Xms256M -Xmx512M DeviceInfo. They are passed to every MPJ process. In Eclipse they go into Arguments → VM arguments.
- **Application arguments:** written after the class name or -jar file, e.g. ... DeviceInfo a b c. In Eclipse they go into Arguments → Program arguments.
- **Retrieving them:** String[] appArgs = MPI.Init(args); returns only the user arguments [a, b, c]; the MPJ runtime arguments are removed.

**Passing Heap Limits and Arguments with mpjrun**

*Now we perform:* Ran DeviceInfo with -Xms256M -Xmx512M and the arguments a b c from the command prompt.  
*Important (boxed in red):* The mpjrun command and each rank reporting max heap = 512 MB and app args = [a, b, c].

![Passing Heap Limits and Arguments with mpjrun](../screenshots/annotated/q2_jvmargs.png)

**Program and VM Arguments in the Eclipse Run Configuration**

*Now we perform:* Entered a b c as program arguments and -Xms256M -Xmx512M as VM arguments for the DeviceInfo configuration.  
*Important (boxed in red):* The DeviceInfo configuration and both argument fields.

![Program and VM Arguments in the Eclipse Run Configuration](../screenshots/annotated/e_q2_cfg_args.png)

**DeviceInfo Output in Eclipse**

*Now we perform:* Ran the configuration; both ranks read the heap limit and the arguments returned by MPI.Init().  
*Important (boxed in red):* max heap = 512 MB, app args = [a, b, c] and the Allreduce check.

![DeviceInfo Output in Eclipse](../screenshots/annotated/e_q2_out.png)

## 2.6 Enabling Log Levels

| Component | Property in %MPJ_HOME%\conf\mpjexpress.conf | Log file |
|---|---|---|
| mpjrun script | mpjexpress.mpjrun.loglevel = DEBUG | mpjrun.log in the current directory |
| Core library | mpjexpress.mpi.loglevel = DEBUG | %MPJ_HOME%\logs\<user>-mpj-<rank>.log |
| MPJ daemons | mpjexpress.mpjdaemon.loglevel = DEBUG | %MPJ_HOME%\logs\daemon-<machine>.log |

The three properties were changed from OFF to DEBUG, the runtime was used, and the original OFF values were restored afterwards.

**DEBUG Logging Enabled and Log Files Generated**

*Now we perform:* Showed the DEBUG log levels, ran a job and listed the log files that were produced.  
*Important (boxed in red):* The three DEBUG properties and the mpjrun.log, daemon-zyx.log and zyx74-mpj-<rank>.log files.

![DEBUG Logging Enabled and Log Files Generated](../screenshots/annotated/q2_logging.png)

