@echo off
REM Test batch file for Internship Placement Management System — change password flow
REM IMPORTANT: Run this batch file from Command Prompt (cmd.exe), not PowerShell!
REM This script compiles and runs the Java app, logs in as student, changes password, logs out, and re-logs in with new password.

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
echo Running password-change test scenario...
echo.

REM Create a temporary input file with test commands
REM Flow: Student login -> Change password -> Logout -> Student login (new pwd) -> Logout -> Quit
(echo 1
echo U2310001A
echo password
echo 6
echo password
echo newpassword
echo newpassword
echo 7
echo 1
echo U2310001A
echo newpassword
echo 7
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
echo Test 4 completed
echo Resetting accounts to baseline from backup...
call "%~dp0test_reset.bat"

echo.
pause
