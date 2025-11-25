@echo off
echo ========================================
echo Compiling and Running Task Management System
echo ========================================
echo.

call compile.bat

if %ERRORLEVEL% EQU 0 (
    echo.
    echo ========================================
    echo Starting application...
    echo ========================================
    echo.
    call run.bat
)

