@echo off

echo ==================================
echo OpenCart Automation Execution
echo ==================================

cd /d K:\HybridFramework\OpenCart

mvn clean test

echo.
echo Execution Completed
echo.

pause