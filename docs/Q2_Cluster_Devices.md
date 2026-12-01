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

