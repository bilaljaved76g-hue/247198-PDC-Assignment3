@call "%~dp0env.bat"
@cd /d %A3%
@cls
@echo on
git remote -v
git rev-list --count HEAD
git log --oneline -18
@title MPJ-A3-DONE
