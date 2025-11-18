@echo off
REM Test 26: Internship Application Rejection After Closing Date
REM This test verifies that a student cannot apply for an internship
REM if the closing date has already passed.

REM reset accounts to baseline for deterministic flow
call "%~dp0test_reset.bat"

REM remove existing internships and applications for a clean state
del /Q data\internships.csv >nul 2>&1
del /Q data\applications.csv >nul 2>&1

set "JAVA_HOME=%USERPROFILE%\.vscode\extensions\redhat.java-1.47.0-win32-x64\jre\21.0.8-win32-x86_64"
set "PATH=%JAVA_HOME%\bin;%PATH%"

echo Compiling Java files...
javac *.java
if errorlevel 1 (
    echo Compilation failed!
    exit /b 1
)
echo Compilation successful!

echo Testing internship application rejection after closing date...
(
REM CompanyRep creates internship with closing date already passed
echo 2
echo 1
echo rep1
echo password

echo 1
echo Expired Internship
echo This internship has already closed
echo Basic
echo Computer Science
echo 2025-11-18
echo 2025-11-17
echo 2

echo 9

REM CCStaff approves the internship
echo 3
echo sng001
echo password

echo 2
echo I0001
echo A

echo 7

REM Student logs in and tries to apply for the expired internship
echo 1
echo U2310001A
echo password

REM Try to apply for internship with past closing date
echo 2
echo I0001

REM View applications (should show none)
echo 3

REM Logout
echo 9

REM Quit
echo 4
)>test_input.txt

if "%~1"=="" (
    type test_input.txt | java Main
    del test_input.txt
) else (
    if exist "%~1" (
        type "%~1" | java Main
    ) else (
        echo Test file not found: %~1
    )
)

echo Test 26 completed.
pause
