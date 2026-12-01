@call "%~dp0env.bat"
@cls
@echo on
java -version
echo %MPJ_HOME%
dir /b "%MPJ_HOME%\lib\mpj.jar" "%MPJ_HOME%\lib\starter.jar"
dir /b C:\MPJLab\Debugger\MPJ_Express_Debugger
dir /b C:\MPJLab\Eclipse\eclipse\eclipse.exe
@title MPJ-A3-DONE
