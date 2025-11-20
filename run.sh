#!/bin/bash

# TaskTorch Run Script
# This script builds and runs the TaskTorch application

echo "=========================================="
echo "TaskTorch - Homework & Deadline Organizer"
echo "=========================================="
echo ""

# Navigate to the project directory
cd "$(dirname "$0")"

echo "Current directory: $(pwd)"
echo ""

# Check if Maven is installed
if ! command -v mvn &> /dev/null
then
    echo "❌ Maven is not installed or not in PATH"
    echo "Please install Maven: https://maven.apache.org/install.html"
    exit 1
fi

echo "✓ Maven found: $(mvn --version | head -n 1)"
echo ""

# Clean and compile
echo "📦 Building project..."
mvn clean compile

if [ $? -ne 0 ]; then
    echo "❌ Build failed!"
    exit 1
fi

echo "✓ Build successful!"
echo ""

# Run the application
echo "🚀 Starting TaskTorch application..."
echo ""
mvn javafx:run

