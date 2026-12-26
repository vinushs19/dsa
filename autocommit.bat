
@echo off
title Git Auto-Commit Watcher

:: Change to your project folder (if running this file from outside the folder)
:: cd /d "C:\path\to\your\folder"

:: How often to check for changes (in milliseconds: 500 = 0.5 seconds)
set INTERVAL=100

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

@REM @echo off
@REM title Git Auto-Commit Watcher

@REM :: Change to your project folder (if running this file from outside the folder)
@REM :: cd /d "C:\path\to\your\folder"

@REM :: How often to check for changes (in seconds)
@REM set INTERVAL=0.5

@REM echo Watching "%cd%" for changes...
@REM echo Press Ctrl+C to stop.
@REM echo.

@REM :loop
@REM :: Check if there are any modified, added, or deleted files
@REM git status --porcelain | findstr . >nul
@REM if %errorlevel% equ 0 (
@REM     echo [%time%] Changes detected. Committing offline...
@REM     git add -A
@REM     git commit -m ": %date% %time%"
@REM     echo [%time%] Done!
@REM     echo.
@REM )

@REM :: Wait before checking again
@REM timeout /t %INTERVAL% /nobreak >nul
@REM goto loop
