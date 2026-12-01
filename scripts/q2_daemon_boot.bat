@call "%~dp0env.bat"
@cd /d %A3%\Q2_ClusterDevices
@cls
@echo on
type machines
call mpjdaemon.bat -boot
call mpjdaemon.bat -status
@title MPJ-A3-DONE
