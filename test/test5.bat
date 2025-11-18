@echo off
REM Test batch file for Internship Placement Management System — company rep registration + approval
REM IMPORTANT: Run this batch file from Command Prompt (cmd.exe), not PowerShell!
REM This script registers a new Company Rep, attempts login before approval, approves via CCStaff, then logs in again.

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
echo Running CompanyRep registration ^& approval scenario...
echo.

REM Create a temporary input file with test commands
REM Flow: Register CompanyRep (rep3@company.com) -> Attempt login (pending) -> CCStaff approves -> CompanyRep logs in (approved)
(echo 2
echo 2
echo rep3@company.com
echo Rep New
echo password
echo NewCo
echo HR
echo Manager

REM Try logging in as the new rep (should be pending)
echo 2
echo 1
echo rep3@company.com
echo password

REM CCStaff logs in and approves the rep
echo 3
echo sng001
echo password
echo 1
echo rep3@company.com
echo A
echo 7

REM Now login as company rep again (approved)
echo 2
echo 1
echo rep3@company.com
echo password
echo 9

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
echo Test 5 completed
echo Resetting accounts to baseline from backup...
call "%~dp0test_reset.bat"

echo.
pause
