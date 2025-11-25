@echo off
echo ========================================
echo Running with System Java
echo ========================================
echo.

REM Use system Java instead of VS Code's bundled Java
java -cp "target/classes;lib/h2-2.2.224.jar" com.taskmanager.Main

pause

