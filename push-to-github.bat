@echo off
echo ========================================
echo Push to GitHub - Task Management System
echo ========================================
echo.

REM Check if git is initialized
if not exist ".git" (
    echo Initializing git repository...
    git init
    echo.
)

echo Step 1: Adding all files to git...
git add .

echo.
echo Step 2: Creating commit...
git commit -m "Initial commit: Task Management System - Java OOP, Collections, Stream API, NIO2, JDBC, Multithreading"

if %ERRORLEVEL% NEQ 0 (
    echo.
    echo ERROR: Commit failed!
    echo You may need to configure git user first:
    echo   git config --global user.name "Your Name"
    echo   git config --global user.email "your.email@example.com"
    echo.
    pause
    exit /b 1
)

echo.
echo ========================================
echo Commit successful!
echo ========================================
echo.
echo Next steps:
echo.
echo 1. Go to https://github.com and create a new repository
echo 2. Copy the repository URL (e.g., https://github.com/USERNAME/REPO.git)
echo 3. Run these commands (replace with your URL):
echo.
echo    git remote add origin https://github.com/YOUR_USERNAME/REPO_NAME.git
echo    git branch -M main
echo    git push -u origin main
echo.
echo OR run: setup-github-remote.bat
echo.
pause

