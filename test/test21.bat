@echo off
REM Test 21: CC Staff Approve and Reject Internship Opportunities
REM This test verifies that CC Staff can approve one internship opportunity
REM and reject another, with appropriate status changes.

REM reset accounts to baseline for deterministic flow
call "%~dp0test_reset.bat"

REM remove existing internships and applications for a clean state
del /Q data\internships.csv >nul 2>&1
del /Q data\applications.csv >nul 2>&1
del /Q data\withdrawalRequests.csv >nul 2>&1

set "JAVA_HOME=%USERPROFILE%\.vscode\extensions\redhat.java-1.47.0-win32-x64\jre\21.0.8-win32-x86_64"
set "PATH=%JAVA_HOME%\bin;%PATH%"

echo Compiling Java files...
javac *.java
if errorlevel 1 (
    echo Compilation failed!
    exit /b 1
)
echo Compilation successful!

echo Testing CC Staff approval and rejection of internship opportunities...
(
REM CompanyRep creates first internship
echo 2
echo 1
echo rep1
echo password

echo 1
echo Frontend Development Internship
echo Build responsive web applications
echo Basic
echo Computer Science
echo 2025-11-18
echo 2026-06-30
echo 3

REM CompanyRep creates second internship
echo 1
echo Mobile App Development Internship
echo Develop iOS and Android applications
echo Intermediate
echo Computer Science
echo 2025-11-18
echo 2026-05-31
echo 2

echo 9

REM CCStaff reviews pending internships
echo 3
echo sng001
echo password

echo 2

REM Approve first internship
echo I0001
echo A

REM Go back to approval menu to reject second internship
echo 2

REM Reject second internship
echo I0002
echo R

REM View all internships to confirm statuses
echo 5

echo 7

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

echo Test 21 completed.
pause
