#!/bin/bash

# TaskTorch - Run Application Script
# This script uses Maven to run the JavaFX application

cd "$(dirname "$0")"

echo "🚀 Starting TaskTorch..."
echo ""
echo "Running: mvn clean javafx:run"
echo ""

mvn clean javafx:run

