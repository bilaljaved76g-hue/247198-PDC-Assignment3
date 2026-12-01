@call "%~dp0env.bat"
@cd /d %A3%\Q2_ClusterDevices
@cls
@echo on
call mpjrun.bat -np 2 -Xms256M -Xmx512M DeviceInfo a b c
@title MPJ-A3-DONE
