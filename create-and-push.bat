@echo off
echo ========================================
echo Push to GitHub - Step by Step
echo ========================================
echo.

echo STEP 1: Make sure you've created the repository on GitHub first!
echo.
echo Go to: https://github.com/new
echo Create a repository named: task-management-system
echo (or any name you prefer)
echo.
pause

echo.
echo STEP 2: Enter your GitHub repository URL
echo Example: https://github.com/bunny123-stack/task-management-system.git
echo.
set /p REPO_URL="Enter repository URL: "

if "%REPO_URL%"=="" (
    echo ERROR: No URL provided!
    pause
    exit /b 1
)

echo.
echo STEP 3: Updating remote...
git remote remove origin
git remote add origin %REPO_URL%

echo.
echo Current remote:
git remote -v

echo.
echo ========================================
echo STEP 4: Ready to push!
echo ========================================
echo.
echo When prompted:
echo - Username: Your GitHub username
echo - Password: Use Personal Access Token (NOT your password)
echo.
echo Create token at: https://github.com/settings/tokens
echo.
pause

echo.
echo Pushing to GitHub...
git push -u origin main

if %ERRORLEVEL% EQU 0 (
    echo.
    echo ========================================
    echo SUCCESS! Pushed to GitHub!
    echo ========================================
    echo.
    echo Your code is now at: %REPO_URL%
    echo.
) else (
    echo.
    echo ========================================
    echo Push failed!
    echo ========================================
    echo.
    echo Common issues:
    echo 1. Repository doesn't exist - Create it on GitHub first!
    echo 2. Wrong URL - Check the repository URL is correct
    echo 3. Authentication - Use Personal Access Token, not password
    echo 4. Wrong username - Make sure you're using the correct GitHub username
    echo.
)

pause

