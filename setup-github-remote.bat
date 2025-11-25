@echo off
echo ========================================
echo Setup GitHub Remote
echo ========================================
echo.

set /p GITHUB_URL="Enter your GitHub repository URL (e.g., https://github.com/USERNAME/REPO.git): "

if "%GITHUB_URL%"=="" (
    echo ERROR: No URL provided!
    pause
    exit /b 1
)

echo.
echo Adding remote: %GITHUB_URL%
git remote remove origin 2>nul
git remote add origin %GITHUB_URL%

echo.
echo Setting branch to main...
git branch -M main

echo.
echo ========================================
echo Remote configured!
echo ========================================
echo.
echo Now push with:
echo   git push -u origin main
echo.
echo Or run: push-now.bat
echo.
pause

