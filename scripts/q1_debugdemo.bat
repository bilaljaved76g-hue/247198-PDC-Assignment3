@call "%~dp0env.bat"
@cd /d %A3%\Q1_EclipseDebugger
@cls
@echo on
javac -cp .;%MPJ_HOME%\lib\mpj.jar DebugDemo.java
call mpjrun.bat -np 4 -dev multicore DebugDemo
@title MPJ-A3-DONE
