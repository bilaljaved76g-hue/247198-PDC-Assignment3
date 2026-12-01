@call "%~dp0env.bat"
@cd /d %A3%\Q1_EclipseDebugger
@cls
@echo on
type mpj-debug.conf
type %MPJ_HOME%\conf\local2.conf
if exist mpjdev.conf del /F mpjdev.conf
dir /b
@title MPJ-A3-DONE
