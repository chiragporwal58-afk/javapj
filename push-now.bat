@echo off
echo ========================================
echo Pushing to GitHub
echo ========================================
echo.

REM Check if remote exists
git remote get-url origin >nul 2>&1
if %ERRORLEVEL% NEQ 0 (
    echo ERROR: No remote configured!
    echo.
    echo Run: setup-github-remote.bat first
    echo.
    pause
    exit /b 1
)

echo Remote URL:
git remote get-url origin
echo.

echo Pushing to GitHub...
git push -u origin main

if %ERRORLEVEL% EQU 0 (
    echo.
    echo ========================================
    echo SUCCESS! Pushed to GitHub!
    echo ========================================
    echo.
) else (
    echo.
    echo ========================================
    echo Push failed!
    echo ========================================
    echo.
    echo Common issues:
    echo - Authentication: Use Personal Access Token, not password
    echo - Repository doesn't exist: Create it on GitHub first
    echo - Branch name: Try 'git branch -M main' if needed
    echo.
)

pause

