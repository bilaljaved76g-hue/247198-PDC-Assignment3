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

