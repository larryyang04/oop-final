#!/bin/bash
# Run script for the Insurance Form Management System

# Check if classes exist
if [ ! -d "target/classes" ]; then
    echo "Classes not found. Compiling first..."
    ./compile.sh
fi

echo "Running application..."
java -cp target/classes com.insuranceform.Main

