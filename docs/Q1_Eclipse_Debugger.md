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

