@call "%~dp0env.bat"
@cd /d %A3%\Q2_ClusterDevices
@cls
@echo on
findstr /I "loglevel" %MPJ_HOME%\conf\mpjexpress.conf
call mpjrun.bat -np 2 DeviceInfo
dir /b mpjrun.log
dir /b %MPJ_HOME%\logs
@title MPJ-A3-DONE
