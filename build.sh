#!/bin/bash

# ========================================
# Student Management System - Build Script
# Linux/Mac Shell Script
# ========================================

echo ""
echo "========================================"
echo " Student Management System - Build"
echo "========================================"
echo ""

# Check if Java is installed
echo "Checking Java installation..."
if ! command -v java &> /dev/null; then
    echo "Error: Java is not installed or not in PATH"
    exit 1
fi

java -version

# Create bin directory if it doesn't exist
if [ ! -d "bin" ]; then
    echo "Creating bin directory..."
    mkdir -p bin
fi

# Set classpath
CLASSPATH="lib/*:bin/"

# Compile Java files
echo ""
echo "Compiling Java files..."

javac -cp "$CLASSPATH" -d bin src/com/studentmanagement/model/*.java
if [ $? -ne 0 ]; then
    echo ""
    echo "Error: Compilation failed while compiling model classes!"
    exit 1
fi

javac -cp "$CLASSPATH" -d bin src/com/studentmanagement/util/*.java
if [ $? -ne 0 ]; then
    echo ""
    echo "Error: Compilation failed while compiling util classes!"
    exit 1
fi

javac -cp "$CLASSPATH" -d bin src/com/studentmanagement/dao/*.java
if [ $? -ne 0 ]; then
    echo ""
    echo "Error: Compilation failed while compiling DAO classes!"
    exit 1
fi

javac -cp "$CLASSPATH" -d bin src/com/studentmanagement/StudentManagementApp.java
if [ $? -ne 0 ]; then
    echo ""
    echo "Error: Compilation failed while compiling main application!"
    exit 1
fi

echo ""
echo "Compilation successful!"
echo ""
echo "========================================"
echo " Build completed successfully!"
echo "========================================"
echo ""
echo "To run the application, execute:"
echo "java -cp 'lib/*:bin' com.studentmanagement.StudentManagementApp"
echo ""
