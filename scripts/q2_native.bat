@call "%~dp0env.bat"
@cls
@echo on
dir /b %MPJ_HOME%\src\mpjdev\natmpjdev\lib
where mpiexec
dir /b "C:\Program Files\Microsoft MPI"
dir /b %MPJ_HOME%\lib\nativempjdev.dll
@title MPJ-A3-DONE
