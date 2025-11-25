@echo off
echo ========================================
echo Clear GitHub Credentials
echo ========================================
echo.

echo This will clear cached GitHub credentials.
echo You'll need to enter credentials again when pushing.
echo.

pause

echo.
echo Clearing credentials...
git credential-manager erase https://github.com 2>nul

if %ERRORLEVEL% NEQ 0 (
    echo.
    echo Note: If credential-manager command failed, manually clear:
    echo 1. Open Windows Credential Manager
    echo 2. Go to Windows Credentials
    echo 3. Remove: git:https://github.com
    echo.
)

echo.
echo ========================================
echo Credentials cleared!
echo ========================================
echo.
echo Next steps:
echo 1. Create Personal Access Token for chiragporwal58-afk
echo    Go to: https://github.com/settings/tokens
echo.
echo 2. Push again:
echo    git push -u origin main
echo.
echo 3. When asked for credentials:
echo    Username: chiragporwal58-afk
echo    Password: Your Personal Access Token
echo.
pause

