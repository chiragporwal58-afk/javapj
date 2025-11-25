@echo off
echo ========================================
echo Fix GitHub Remote URL
echo ========================================
echo.

echo Current remote:
git remote -v
echo.

echo ========================================
echo Options:
echo ========================================
echo 1. Remove existing remote and set new one
echo 2. Just show current remote
echo 3. Exit
echo.

set /p choice="Enter choice (1-3): "

if "%choice%"=="1" (
    echo.
    set /p NEW_URL="Enter your GitHub repository URL (e.g., https://github.com/USERNAME/REPO.git): "
    
    if "%NEW_URL%"=="" (
        echo ERROR: No URL provided!
        pause
        exit /b 1
    )
    
    echo.
    echo Removing old remote...
    git remote remove origin
    
    echo Adding new remote: %NEW_URL%
    git remote add origin %NEW_URL%
    
    echo.
    echo Updated remote:
    git remote -v
    
    echo.
    echo ========================================
    echo Remote updated!
    echo ========================================
    echo.
    echo Now you can push with:
    echo   git push -u origin main
    echo.
    echo Or run: push-now.bat
    echo.
    
) else if "%choice%"=="2" (
    echo.
    git remote -v
    echo.
) else (
    exit /b 0
)

pause

