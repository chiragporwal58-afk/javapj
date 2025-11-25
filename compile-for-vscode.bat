@echo off
echo ========================================
echo Compiling for VS Code Java 21
echo ========================================
echo.

REM Create target directory if it doesn't exist
if not exist "target\classes" mkdir target\classes

REM Check if H2 JAR exists
if not exist "lib\h2-2.2.224.jar" (
    echo ERROR: H2 Database JAR not found!
    pause
    exit /b 1
)

echo Compiling with Java 21 target (for VS Code compatibility)...
echo.

REM Compile with Java 21 target (using --release for better compatibility)
javac --release 21 -cp "lib/h2-2.2.224.jar" -d target/classes -sourcepath src/main/java src/main/java/com/taskmanager/model/*.java src/main/java/com/taskmanager/exception/*.java src/main/java/com/taskmanager/util/*.java src/main/java/com/taskmanager/dao/*.java src/main/java/com/taskmanager/service/*.java src/main/java/com/taskmanager/thread/*.java src/main/java/com/taskmanager/Main.java

if %ERRORLEVEL% EQU 0 (
    echo.
    echo ========================================
    echo Compilation successful!
    echo Classes are now compatible with Java 21
    echo ========================================
    echo.
    echo You can now run from VS Code using F5 or Ctrl+F5
    echo.
) else (
    echo.
    echo ========================================
    echo Compilation failed!
    echo ========================================
    echo.
)

pause

