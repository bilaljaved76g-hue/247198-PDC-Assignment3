@call "%~dp0env.bat"
@cls
@echo on
copy /Y C:\MPJLab\Debugger\MPJ_Express_Debugger\MPJ_Express_Debugger_1.0.0.jar C:\MPJLab\Eclipse\eclipse\plugins\
dir C:\MPJLab\Eclipse\eclipse\plugins | findstr /I "MPJ"
@title MPJ-A3-DONE
