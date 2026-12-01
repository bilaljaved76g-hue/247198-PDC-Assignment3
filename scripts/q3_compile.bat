@call "%~dp0env.bat"
@cd /d %A3%\Q3_PingPong
@cls
@echo on
javac -cp .;%MPJ_HOME%\lib\mpj.jar PingPong.java
dir /b
@title MPJ-A3-DONE
