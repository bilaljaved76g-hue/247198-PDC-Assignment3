@call "%~dp0env.bat"
@cd /d %A3%\Q4_ScatterGather
@cls
@echo on
call mpjrun.bat -np 4 ScatterGather
@title MPJ-A3-DONE
