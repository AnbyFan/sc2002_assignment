@echo off
REM Test batch file for Internship Placement Management System — invalid student ID test
REM IMPORTANT: Run this batch file from Command Prompt (cmd.exe), not PowerShell!
REM This script compiles and runs the Java application with automated input, entering an invalid student ID.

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
echo Running invalid-ID test scenario...
echo.

REM Create a temporary input file with test commands
REM Test scenario: try logging in as a non-existent student, then quit the app
(echo 1
echo U9999999A
echo password

REM Invalid CC Staff login
echo 3
echo invalid_staff
echo password

REM Invalid Company Rep login - first select 'Login' option
echo 2
echo 1
echo invalid_rep
echo password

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
echo test 2 completed
pause
