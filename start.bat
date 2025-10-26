@echo off
echo ====================================
echo LMS CLI Application - Quick Start
echo ====================================
echo.

echo Step 1: Compiling...
echo.

REM Create bin directory if it doesn't exist
if not exist "bin" mkdir bin

REM Compile all Java files
javac -d bin -sourcepath src src\com\lms\Main.java src\com\lms\data\*.java src\com\lms\models\*.java src\com\lms\services\*.java src\com\lms\utils\*.java

if %errorlevel% equ 0 (
    echo Compilation successful!
    echo.
    echo Step 2: Running application...
    echo.
    echo ====================================
    echo.
    java -cp bin com.lms.Main
) else (
    echo.
    echo ====================================
    echo Compilation failed! Please check the errors above.
    echo ====================================
    pause
)
