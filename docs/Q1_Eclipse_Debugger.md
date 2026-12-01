# Question 1: IDE Setup, Debugger Plugin Integration and Multicore/Remote Debugging

## 1.1 System Prerequisites

- **Java Development Kit:** Java 1.6 or higher is mandatory for MPJ Express. Temurin JDK 21 is installed and is used both by Eclipse and by the MPJ processes.
- **Eclipse IDE for Java Developers:** provides the editor, the run/debug launchers and the Debug perspective. Version 2020-06 is extracted to C:\MPJLab\Eclipse.
- **MPJ Express (v0.44):** unpacked to C:\MPJLab\MPJ\mpj-v0_44. Its lib folder holds mpj.jar (API) and starter.jar (runtime). MPJ_HOME must point to this folder.
- **MPJ Express Debugger package:** the archive that contains the Eclipse plugin MPJ_Express_Debugger_1.0.0.jar.
- **Administrator rights:** needed to write into the Eclipse plugins folder when Eclipse is installed in a protected location and to set system environment variables.

**Verifying the Prerequisites**

*Now we perform:* Checked the JDK version, the MPJ_HOME path, mpj.jar/starter.jar, the unpacked debugger JAR and eclipse.exe from the command prompt.  
*Important (boxed in red):* The Java 21 version, the MPJ_HOME path, mpj.jar and starter.jar, MPJ_Express_Debugger_1.0.0.jar and eclipse.exe.

![Verifying the Prerequisites](../screenshots/annotated/q1_prereq.png)

## 1.2 Installing the MPJ Express Debugger Plugin

1. Unpack the MPJ Express Debugger package (debugger.zip) with Expand-Archive or any unzip tool; it produces the folder MPJ_Express_Debugger containing MPJ_Express_Debugger_1.0.0.jar.
2. Copy the JAR into the plugins directory of Eclipse: copy MPJ_Express_Debugger_1.0.0.jar C:\MPJLab\Eclipse\eclipse\plugins\.
3. Launch Eclipse with Administrator privileges: right-click eclipse.exe and choose Run as administrator (optionally start it once with eclipse.exe -clean so the plugin cache is rebuilt). Administrator mode lets Eclipse register the new bundle when its folder is write-protected. In this setup Eclipse lives in the user-writable C:\MPJLab folder, so the plugin was also picked up by a normal start.
4. Verify the installation: open Run → Run Configurations. The launch type MPJExpress Application must be listed; Debug Configurations must also list Remote MPJExpress Application.

**Unpacking the MPJ Express and Debugger Packages (Lab 10)**

*Now we perform:* Expanded eclipse.zip, mpj.zip and debugger.zip into separate folders with PowerShell Expand-Archive.  
*Important (boxed in red):* The Expand-Archive commands, the mpj-v0_44 folder (MPJ_HOME) and the MPJ_Express_Debugger folder.

![Unpacking the MPJ Express and Debugger Packages (Lab 10)](../screenshots/annotated/lab10_img4.png)

**Copying the Debugger JAR into the Eclipse Plugins Directory**

*Now we perform:* Copied MPJ_Express_Debugger_1.0.0.jar into C:\MPJLab\Eclipse\eclipse\plugins and listed the folder to confirm it.  
*Important (boxed in red):* The copy command with "1 file(s) copied" and the JAR now present in the plugins directory.

![Copying the Debugger JAR into the Eclipse Plugins Directory](../screenshots/annotated/q1_plugin.png)

**Launching the Eclipse IDE (Lab 10)**

*Now we perform:* Started Eclipse IDE for Java Developers after the plugin was copied.  
*Important (boxed in red):* The Eclipse welcome screen confirms that the IDE starts with the plugin installed.

![Launching the Eclipse IDE (Lab 10)](../screenshots/annotated/lab10_img5.png)

**Opening Run Configurations from the Run Menu**

*Now we perform:* Opened the Run menu of Eclipse to reach the launch configuration dialog.  
*Important (boxed in red):* The Run Configurations... entry.

![Opening Run Configurations from the Run Menu](../screenshots/annotated/e_runmenu.png)

**MPJExpress Application Listed in Run Configurations**

*Now we perform:* The Run Configurations dialog lists the new launch type, proving that the debugger plugin is loaded.  
*Important (boxed in red):* MPJExpress Application with the configurations DeviceInfo, HelloWorld, PingPong and ScatterGather.

![MPJExpress Application Listed in Run Configurations](../screenshots/annotated/e_runcfg0.png)

## 1.3 Creating the Java Project and Linking mpj.jar

1. File → New → Java Project, enter the name 247198JAVA and press Next (not Finish) to open Java Settings.
2. On the Libraries tab choose Add External JARs... and select %MPJ_HOME%\lib\mpj.jar, then press Finish.
3. Right-click src → New → Class to add the MPJ programs (HelloWorld, DebugDemo, DeviceInfo, PingPong, ScatterGather). Every program imports mpi.* and starts with MPI.Init(args).

**Creating the Java Project 247198JAVA (Lab 10)**

*Now we perform:* Entered the project name and pressed Next so the Java Settings page opens.  
*Important (boxed in red):* The project name 247198JAVA and the Next > button.

![Creating the Java Project 247198JAVA (Lab 10)](../screenshots/annotated/lab10_img7.png)

**Linking the External mpj.jar Library (Lab 10)**

*Now we perform:* Added mpj.jar from C:\MPJLab\MPJ\mpj-v0_44\lib through Add External JARs.  
*Important (boxed in red):* The Add External JARs... button and the mpj.jar entry on the build path.

![Linking the External mpj.jar Library (Lab 10)](../screenshots/annotated/lab10_img8.png)

**Project Structure in the Package Explorer**

*Now we perform:* Refreshed the project; all five MPJ programs compile without errors.  
*Important (boxed in red):* The 247198JAVA project with its source files.

![Project Structure in the Package Explorer](../screenshots/annotated/e_03.png)

## 1.4 Configuring a Multicore Run Configuration

Select the class, open Run → Run Configurations, double-click MPJExpress Application to create a configuration, and fill the tabs:

- **Main tab:** Project = 247198JAVA and Main class = the class to run.
- **MPJ Parameters tab:** np = number of processes (4 here), dev = multicore, and MPJ_HOME = C:\MPJLab\MPJ\mpj-v0_44 (the environment path is mandatory; the dialog shows "MPJ_HOME is mandatory").
- Press Apply, then Run. In the multicore device each MPJ process is a Java thread inside one JVM.

## 1.5 Local Debugging Workflow (debug = 8000)

1. In the MPJ Parameters tab press Add... and create the parameter Name = debug, Value = 8000. The JVM is then started with a JDWP agent that listens on port 8000.
2. Open the source and place a breakpoint by double-clicking the left ruler (or Ctrl+Shift+B). In DebugDemo the breakpoint is on line 19: int partial = square(me);
3. Run the configuration. The console prints "Listening for transport dt_socket at address: 8000" and the program waits.
4. Open Run → Debug Configurations → Remote MPJExpress Application → New. Set Project = 247198JAVA, Connection Type = Multicore, Host = localhost and Port = 8000, then press Debug.
5. Accept Switch in the Confirm Perspective Switch dialog. The Debug Perspective shows one thread per MPJ process (Thread [0] ... Thread [3]) suspended at the breakpoint, and the Variables view shows me and size for the selected rank.

**Multicore Run Configuration with the debug Parameter**

*Now we perform:* Configured DebugDemo with np = 4, dev = multicore, MPJ_HOME and the extra parameter debug = 8000.  
*Important (boxed in red):* The DebugDemo configuration, np/dev values and the debug = 8000 parameter.

![Multicore Run Configuration with the debug Parameter](../screenshots/annotated/e_q1_cfg_debug.png)

**Placing a Breakpoint in DebugDemo.java**

*Now we perform:* Placed a line breakpoint on line 19, where every rank calls square(me).  
*Important (boxed in red):* Line 19 with the breakpoint marker in the ruler.

![Placing a Breakpoint in DebugDemo.java](../screenshots/annotated/e_q1_breakpoint.png)

**Application Waiting for the Debugger on Port 8000**

*Now we perform:* Ran the configuration; MPJ Express started in the multicore configuration and the JVM waits for a debugger.  
*Important (boxed in red):* "Listening for transport dt_socket at address: 8000".

![Application Waiting for the Debugger on Port 8000](../screenshots/annotated/e_q1_listening.png)

**Remote MPJExpress Application in Debug Configurations**

*Now we perform:* Opened Run → Debug Configurations; the plugin adds the Remote MPJExpress Application launch type.  
*Important (boxed in red):* Remote MPJExpress Application and the DebugDemo Remote configuration.

![Remote MPJExpress Application in Debug Configurations](../screenshots/annotated/e_q1_debugcfg.png)

**Remote Debug Connection Settings**

*Now we perform:* Set Connection Type = Multicore, Host = localhost and Port = 8000 (the same port as the debug parameter) and pressed Debug.  
*Important (boxed in red):* The selected configuration, the Multicore connection type and the host/port values.

![Remote Debug Connection Settings](../screenshots/annotated/e_q1_remote.png)

**Switching to the Debug Perspective**

*Now we perform:* The debugger attached and hit the breakpoint, so Eclipse offered to open the Debug Perspective.  
*Important (boxed in red):* The Confirm Perspective Switch message and the Switch button.

![Switching to the Debug Perspective](../screenshots/annotated/e_q1_switch.png)

**Debug Perspective: Four Process Threads Suspended**

*Now we perform:* All four MPJ processes are suspended at line 19; the stack of Thread [0] and its variables are visible.  
*Important (boxed in red):* The VM at localhost:8000, Thread [0]–[3] suspended at line 19, the current line and me = 0, size = 4.

![Debug Perspective: Four Process Threads Suspended](../screenshots/annotated/e_q1_suspended.png)

## 1.6 Inspecting Process Threads with Step Into, Step Over and Step Return

| Control | Key | What it does in an MPJ program |
|---|---|---|
| Step Into | F5 | Executes the current line and enters the called method, e.g. moves from main() into square(int). |
| Step Over | F6 | Executes the current line completely (including calls) and stops on the next line of the same method. |
| Step Return | F7 | Runs to the end of the current method and returns to the caller (back to main()). |
| Resume | F8 | Continues the selected thread or, when the VM node is selected, all MPJ threads. |

Selecting a different thread in the Debug view switches the stack and the Variables view to that rank, so every MPJ process can be inspected independently.

**Step Into (F5) – Entering square(int)**

*Now we perform:* Pressed Step Into on Thread [0]; execution moved from main() into the square() method.  
*Important (boxed in red):* DebugDemo.square(int) line 35 on top of the stack, the highlighted line and value = 0.

![Step Into (F5) – Entering square(int)](../screenshots/annotated/e_q1_stepinto.png)

**Step Return (F7) – Back in main()**

*Now we perform:* Pressed Step Return; square() finished and control returned to the caller.  
*Important (boxed in red):* DebugDemo.main(String[]) line 19 again on top of the stack.

![Step Return (F7) – Back in main()](../screenshots/annotated/e_q1_stepreturn.png)

**Step Over (F6) – Moving to the Next Line**

*Now we perform:* Pressed Step Over; line 19 completed and the debugger stopped on line 20.  
*Important (boxed in red):* main() at line 20 and the new variable partial = 0.

![Step Over (F6) – Moving to the Next Line](../screenshots/annotated/e_q1_stepover.png)

**Resuming All Threads – Program Completed**

*Now we perform:* Selected the VM and pressed Resume; all ranks finished, Reduce summed the squares and both launches terminated.  
*Important (boxed in red):* The terminated launches (exit value 0) and the output "Sum of squares of all ranks = 14".

![Resuming All Threads – Program Completed](../screenshots/annotated/e_q1_resumed.png)

## 1.7 Remote Debugging: Multicore Mode vs Cluster Mode

| Aspect | Multicore mode | Cluster mode |
|---|---|---|
| Process model | All ranks are threads of one JVM on the local host. | Each rank is a separate JVM started by the MPJ daemon on a compute node. |
| Debug endpoint | One host socket port (debug = 8000) for the whole JVM. | One debug port per process, listed in a configuration file. |
| Eclipse connection | Remote MPJExpress Application, Connection Type = Multicore, Host = localhost, Port = 8000. | Connection Type = Cluster; the plugin reads the configuration file and attaches to every host@port. |
| Debug view | One debug target with Thread [0] ... Thread [n-1]. | One debug target per process / node. |

The cluster configuration file follows the MPJ Express format machinename@read_port@write_port@rank@debug_port. Each process uses two consecutive communication ports, so the entries for processes on the same node must not overlap, and each process gets its own debug port.

**Cluster Debug Configuration File**

*Now we perform:* Displayed the prepared mpj-debug.conf and the sample local2.conf shipped with MPJ Express, and removed a stale mpjdev.conf.  
*Important (boxed in red):* The per-process entries with debug ports and the del command that clears mpjdev.conf.

![Cluster Debug Configuration File](../screenshots/annotated/q1_clusterdebug.png)

## 1.8 Resolving Working Directory State Partition Errors in Cluster Execution

In cluster mode every daemon starts its process in a working directory on its own node. If the nodes do not see the same directory (non-shared file system, different paths) or old run files remain there, the processes start with a partitioned, inconsistent state: classes are not found on some nodes, or mpjrun refuses to start with "Another mpjrun module is already running on this machine". These steps resolve it:

1. Delete the stale mpjdev.conf from the directory that holds the main class or JAR (Known Issue 7 of the manual).
2. Use an identical absolute path on every node or a shared file system (NFS/SMB), so all ranks read the same class files.
3. On a non-shared file system run mpjrun with the -src switch (e.g. mpjrun.bat -np 2 -dev niodev -src HelloWorld) so the working directory is zipped and shipped to every node.
4. Restart the runtime: mpjhalt / mpjdaemon -halt, mpjclean to kill orphan Java processes, then mpjboot / mpjdaemon -boot.
5. Make sure each node's firewall allows the daemon port (40055) and the process ports listed in the configuration file.

