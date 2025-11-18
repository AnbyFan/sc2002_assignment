@echo off
REM Test batch file for Internship Placement Management System — valid IDs with incorrect passwords
REM IMPORTANT: Run this batch file from Command Prompt (cmd.exe), not PowerShell!
REM This script compiles and runs the Java application with automated input, logging in with valid IDs but wrong passwords.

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
echo Running test scenario: valid IDs, incorrect passwords...
echo.

REM Create a temporary input file with test commands
REM Test: Student with valid ID but wrong password, then CCStaff with valid ID but wrong password, then quit.
(echo 1
echo U2310001A
echo wrongpass

REM CCStaff invalid password
echo 3
echo sng001
echo wrongpass

echo 4)>test_input.txt

REM Use optional test file if provided as first argument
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
echo Test 3 completed
pause
