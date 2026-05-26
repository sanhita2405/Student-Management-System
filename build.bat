@echo off
REM ========================================
REM Student Management System - Build Script
REM Windows Batch File
REM ========================================

echo.
echo ========================================
echo  Student Management System - Build
echo ========================================
echo.

REM Check if Java is installed
echo Checking Java installation...
java -version >nul 2>&1
if errorlevel 1 (
    echo Error: Java is not installed or not in PATH
    pause
    exit /b 1
)

REM Create bin directory if it doesn't exist
if not exist "bin" (
    echo Creating bin directory...
    mkdir bin
)

REM Set classpath
set CLASSPATH=lib\*;bin\

REM Compile Java files
echo.
echo Compiling Java files...
javac -cp "%CLASSPATH%" -d bin src\com\studentmanagement\model\*.java
javac -cp "%CLASSPATH%" -d bin src\com\studentmanagement\util\*.java
javac -cp "%CLASSPATH%" -d bin src\com\studentmanagement\dao\*.java
javac -cp "%CLASSPATH%" -d bin src\com\studentmanagement\StudentManagementApp.java

REM Check if compilation was successful
if errorlevel 1 (
    echo.
    echo Error: Compilation failed!
    pause
    exit /b 1
) else (
    echo.
    echo Compilation successful!
    echo.
    echo ========================================
    echo  Build completed successfully!
    echo ========================================
    echo.
    echo To run the application, execute:
    echo java -cp "lib\*;bin" com.studentmanagement.StudentManagementApp
    echo.
    pause
)
