@echo off
echo ========================================
echo Compiling Task Management System
echo ========================================
echo.

REM Create target directory if it doesn't exist
if not exist "target\classes" mkdir target\classes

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

echo Compiling Java source files...
echo.

REM Compile all Java files
javac -cp "lib/h2-2.2.224.jar" -d target/classes -sourcepath src/main/java src/main/java/com/taskmanager/model/*.java src/main/java/com/taskmanager/exception/*.java src/main/java/com/taskmanager/util/*.java src/main/java/com/taskmanager/dao/*.java src/main/java/com/taskmanager/service/*.java src/main/java/com/taskmanager/thread/*.java src/main/java/com/taskmanager/Main.java

if %ERRORLEVEL% EQU 0 (
    echo.
    echo ========================================
    echo Compilation successful!
    echo ========================================
    echo.
    echo Run the application with: run.bat
    echo.
) else (
    echo.
    echo ========================================
    echo Compilation failed!
    echo ========================================
    echo.
    echo Please check the error messages above.
    echo.
)

pause

