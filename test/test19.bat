@echo off
REM Test 19: Student Views Application Status After Company Rep Approval
REM This test verifies that a student can view their application status after
REM the company rep has approved/confirmed it, showing "Successful" status.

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

echo Testing student view of application status after approval...
(
REM CompanyRep creates an internship
echo 2
echo 1
echo rep1
echo password

echo 1
echo Software Engineering Internship
echo Develop software products and services
echo Intermediate
echo Computer Science
echo 2025-11-18
echo 2026-04-30
echo 3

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
echo U2310005E
echo password

echo 2
echo I0001

echo 7

REM CompanyRep approves/confirms the application
echo 2
echo 1
echo rep1
echo password

echo 4
echo A0001
echo A

echo 9

REM Student logs back in and views their applications
echo 1
echo U2310005E
echo password

echo 3

echo 7

REM Student logs back in again and accepts the internship placement
echo 1
echo U2310005E
echo password

echo 4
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

echo Test 19 completed.
pause
