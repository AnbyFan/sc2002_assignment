@echo off
REM Test batch file for Internship Placement Management System — student checks internships
REM IMPORTANT: Run this batch file from Command Prompt (cmd.exe), not PowerShell!
REM This script logs in as a student, views available internships, then logs out.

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
echo Running student internship check scenario...
echo.

REM Create a temporary input file with test commands
REM Flow: Student login -> View Available Internships -> Logout -> Quit
(echo 1
echo U2310001A
echo password
echo 1
echo 7
echo 4)>test_input.txt

REM Run the test input through the application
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
echo Test 6 completed
pause
