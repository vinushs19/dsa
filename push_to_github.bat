@echo off
title GitHub Auto-Push - DSA
cd /d "%~dp0"

echo ==========================================
echo  1. Setting up .gitignore
echo ==========================================
if not exist .gitignore (
    echo *.class> .gitignore
    echo *.bat>> .gitignore
)

echo ==========================================
echo  2. Linking GitHub Repository
echo ==========================================
git init
git branch -M main
git remote remove origin 2>nul
git remote add origin https://github.com/vinushs19/dsa.git

echo ==========================================
echo  3. Syncing with GitHub...
echo ==========================================
git pull origin main --allow-unrelated-histories --no-edit

echo ==========================================
echo  4. Adding and Committing Java files...
echo ==========================================
git rm --cached *.class 2>nul
git add *.java .gitignore
@REM  set /p commit_msg="Enter commit message (or press Enter for default): "
if "%commit_msg%"=="" set commit_msg=Update Java code
git commit -m "%commit_msg%"

echo ==========================================
echo  5. Pushing to GitHub...
echo ==========================================
git push -u origin main

@REM echo ==========================================
@REM echo  Done! Press any key to close.
@REM echo ==========================================
@REM  pause
