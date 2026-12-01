@call "%~dp0env.bat"
@cd /d %A3%\Q4_ScatterGather
@cls
@echo on
javac -cp .;%MPJ_HOME%\lib\mpj.jar ScatterGather.java
dir /b
@title MPJ-A3-DONE
