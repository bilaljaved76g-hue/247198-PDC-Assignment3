@call "%~dp0env.bat"
@cd /d %A3%\Q3_PingPong
@cls
@echo on
call mpjrun.bat -np 2 PingPong
@title MPJ-A3-DONE
