
@echo off
title Git Auto-Commit Watcher

:: Change to your project folder (if running this file from outside the folder)
:: cd /d "C:\path\to\your\folder"

:: How often to check for changes (in milliseconds: 500 = 0.5 seconds)
set INTERVAL=10

echo Watching "%cd%" for changes...
echo Press Ctrl+C to stop.
echo.

:loop
:: Check if there are any modified, added, or deleted files
git status --porcelain | findstr . >nul
if %errorlevel% equ 0 (
    echo [%time%] Changes detected. Committing offline...
    git add -A
    git commit -m ": %date% %time%"
    echo [%time%] Done!
    echo.
)

:: Wait before checking again
powershell -NoProfile -Command "Start-Sleep -Milliseconds %INTERVAL%"
goto loop
