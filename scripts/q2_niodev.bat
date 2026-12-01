@call "%~dp0env.bat"
@cd /d %A3%\Q2_ClusterDevices
@cls
@echo on
javac -cp .;%MPJ_HOME%\lib\mpj.jar DeviceInfo.java
call mpjrun.bat -np 2 -dev niodev DeviceInfo
@title MPJ-A3-DONE
