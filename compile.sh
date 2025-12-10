#!/bin/bash
# Compile script for the Insurance Form Management System

echo "Compiling Java files..."
mkdir -p target/classes

# Compile all Java files at once
javac -d target/classes -sourcepath src/main/java $(find src/main/java -name "*.java")

if [ $? -eq 0 ]; then
    echo "Compilation successful!"
else
    echo "Compilation failed!"
    exit 1
fi

