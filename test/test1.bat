@echo off
REM Test batch file for Internship Placement Management System
REM IMPORTANT: Run this batch file from Command Prompt (cmd.exe), not PowerShell!
REM This script compiles and runs the Java application with automated input

REM Set Java 21 path from VS Code extension
set "JAVA_HOME=%USERPROFILE%\.vscode\extensions\redhat.java-1.47.0-win32-x64\jre\21.0.8-win32-x86_64"
set "PATH=%JAVA_HOME%\bin;%PATH%"

echo Compiling Java files with Java 21...
javac *.java
if errorlevel 1 (
    echo Compilation failed!
    exit /b 1
)
echo Compilation successful!
echo.
echo Running test scenario...
echo.

REM Create a temporary input file with test commands
REM Test scenario: Login as Student, view internships, logout
(echo 1
echo U2310001A
echo password
echo 1
echo 7

REM Log in as CC Staff (valid) and logout
echo 3
echo sng001
echo password
echo 7

REM Log in as Company Rep (valid) and logout
echo 2
echo 1
echo rep1
echo password
echo 9

echo 4)>test_input.txt

REM If a test file path is provided as the first argument, use it: test1.bat test\<your_test_file>.txt
if "%~1"=="" (
    type test_input.txt | java Main

    REM Clean up
    del test_input.txt
) else (
    if exist "%~1" (
        type "%~1" | java Main
    ) else (
        echo Test file not found: %~1
    )
)

echo.
echo test 1 completed
pause
