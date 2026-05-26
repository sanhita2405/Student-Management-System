#!/bin/bash

# ========================================
# Student Management System - Run Script
# Linux/Mac Shell Script
# ========================================

echo ""
echo "========================================"
echo " Student Management System"
echo "========================================"
echo ""

# Check if bin directory exists and has compiled classes
if [ ! -f "bin/com/studentmanagement/StudentManagementApp.class" ]; then
    echo "Warning: Application not compiled yet!"
    echo ""
    echo "Run ./build.sh first to compile the project."
    echo ""
    exit 1
fi

# Check if JDBC driver exists
if [ ! -f lib/mysql-connector-java*.jar ]; then
    echo "Warning: MySQL JDBC Driver not found!"
    echo ""
    echo "Please download mysql-connector-java from:"
    echo "https://dev.mysql.com/downloads/connector/j/"
    echo ""
    echo "Extract and place the JAR file in the lib/ directory"
    echo ""
    exit 1
fi

# Run the application
echo "Starting Student Management System..."
echo ""

CLASSPATH="lib/*:bin/"

java -cp "$CLASSPATH" com.studentmanagement.StudentManagementApp
