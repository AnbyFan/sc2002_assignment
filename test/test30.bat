@echo off
REM Test 30: CC Staff Report Generation
REM This test verifies that CC staff can generate reports filtering internships
REM by various criteria (status, major, level, closing date, or view all)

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

echo Testing CC Staff Report Generation...
(
REM CompanyRep creates 3 internships with different statuses (1 pending, 2 will be approved)
echo 2
echo 1
echo rep1
echo password

echo 1
echo Basic CS Internship
echo Work with fundamental CS concepts
echo Basic
echo Computer Science
echo 2025-11-18
echo 2026-12-31
echo 5

echo 1
echo Intermediate DS Internship
echo Work with Data Science and ML
echo Intermediate
echo Data Science and AI
echo 2025-11-18
echo 2026-12-31
echo 3

echo 1
echo Advanced Backend Internship
echo Build scalable backend systems
echo Advanced
echo Computer Science
echo 2025-11-18
echo 2026-01-15
echo 2

echo 9

REM CCStaff approves first two internships (leaves third pending)
echo 3
echo sng001
echo password

echo 2
echo I0001
echo A

echo 2
echo I0002
echo A

REM Generate report: View All internships
echo 4
echo 5

REM Go back to generate another report: Filter by Status = Pending
echo 4
echo 1
echo Pending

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

echo Test 30 completed.
pause
