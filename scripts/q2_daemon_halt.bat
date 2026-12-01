@call "%~dp0env.bat"
@cd /d %A3%\Q2_ClusterDevices
@cls
@echo on
type %MPJ_HOME%\bin\mpjclean
type %MPJ_HOME%\bin\mpjstatus
call mpjdaemon.bat -halt
call mpjdaemon.bat -status
@title MPJ-A3-DONE
