@echo off
REM ========================================
REM Student Management System - Run Script
REM Windows Batch File
REM ========================================

echo.
echo ========================================
echo  Student Management System
echo ========================================
echo.

REM Check if bin directory exists and has compiled classes
if not exist "bin\com\studentmanagement\StudentManagementApp.class" (
    echo Warning: Application not compiled yet!
    echo.
    echo Run build.bat first to compile the project.
    echo.
    pause
    exit /b 1
)

REM Check if JDBC driver exists
if not exist "lib\mysql-connector-java*.jar" (
    echo Warning: MySQL JDBC Driver not found!
    echo.
    echo Please download mysql-connector-java from:
    echo https://dev.mysql.com/downloads/connector/j/
    echo.
    echo Extract and place the JAR file in the lib\ directory
    echo.
    pause
    exit /b 1
)

REM Run the application
echo Starting Student Management System...
echo.

cd /d %~dp0
set CLASSPATH=lib\*;bin\

java -cp "%CLASSPATH%" com.studentmanagement.StudentManagementApp

pause
