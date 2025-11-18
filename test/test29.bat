@echo off
REM Test 29: Withdrawal Request for Approved Application
REM This test verifies that a student can request withdrawal from a confirmed internship placement,
REM creating a formal withdrawal request for CC staff to approve/reject.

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

echo Testing withdrawal request for approved application...
(
REM CompanyRep creates an internship
echo 2
echo 1
echo rep1
echo password

echo 1
echo Withdrawal Test Internship
echo Test internship for withdrawal requests
echo Basic
echo Computer Science
echo 2025-11-18
echo 2026-12-31
echo 5

echo 9

REM CCStaff approves the internship
echo 3
echo sng001
echo password

echo 2
echo I0001
echo A

echo 7

REM Student applies for the internship
echo 1
echo U2310001A
echo password

echo 2
echo I0001

echo 7

REM CompanyRep approves the application
echo 2
echo 1
echo rep1
echo password

echo 4
echo A0001
echo A

echo 9

REM Student accepts the placement
echo 1
echo U2310001A
echo password

echo 4
echo A0001

echo 7

REM Student logs back in and requests withdrawal from confirmed placement (should create withdrawal request)
echo 1
echo U2310001A
echo password

echo 5
echo A0001

echo 7

REM Student logs back in again and tries to request withdrawal from same confirmed placement (should fail - already has pending request)
echo 1
echo U2310001A
echo password

echo 5
echo A0001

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

echo Test 29 completed.
pause
