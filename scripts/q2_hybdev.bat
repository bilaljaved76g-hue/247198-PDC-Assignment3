@call "%~dp0env.bat"
@cd /d %A3%\Q2_ClusterDevices
@cls
@echo on
call mpjrun.bat -np 4 -dev hybdev DeviceInfo
@title MPJ-A3-DONE
