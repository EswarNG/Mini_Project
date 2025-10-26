@echo off
echo Compiling LMS CLI Application...
echo.

REM Create bin directory if it doesn't exist
if not exist "bin" mkdir bin

REM Compile all Java files
javac -d bin -sourcepath src src\com\lms\Main.java src\com\lms\data\*.java src\com\lms\models\*.java src\com\lms\services\*.java src\com\lms\utils\*.java

if %errorlevel% equ 0 (
    echo.
    echo ====================================
    echo Compilation successful!
    echo ====================================
    echo.
    echo Run the application using: run.bat
) else (
    echo.
    echo ====================================
    echo Compilation failed! Please check the errors above.
    echo ====================================
)

pause
