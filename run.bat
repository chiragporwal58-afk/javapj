@echo off
echo ========================================
echo Running Task Management System
echo ========================================
echo.

REM Check if classes exist
if not exist "target\classes\com\taskmanager\Main.class" (
    echo ERROR: Classes not found!
    echo.
    echo Please compile first using: compile.bat
    echo.
    pause
    exit /b 1
)

REM Check if H2 JAR exists
if not exist "lib\h2-2.2.224.jar" (
    echo ERROR: H2 Database JAR not found!
    echo.
    echo Please download h2-2.2.224.jar from:
    echo https://repo1.maven.org/maven2/com/h2database/h2/2.2.224/h2-2.2.224.jar
    echo.
    echo Create a 'lib' folder and place the JAR file there.
    echo.
    pause
    exit /b 1
)

echo Starting application...
echo.

REM Run the application
java -cp "target/classes;lib/h2-2.2.224.jar" com.taskmanager.Main

if %ERRORLEVEL% NEQ 0 (
    echo.
    echo ========================================
    echo Application exited with errors!
    echo ========================================
    echo.
    pause
)

