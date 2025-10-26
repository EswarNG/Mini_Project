@echo off
REM Check if bin directory exists
if not exist "bin" (
    echo Error: bin directory not found!
    echo Please compile the project first using: compile.bat
    pause
    exit /b 1
)

REM Run the application
java -cp bin com.lms.Main
