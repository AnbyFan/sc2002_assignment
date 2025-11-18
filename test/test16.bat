@echo off
REM Test 16: Edit Internship - Approved Opportunities Cannot Be Edited
REM This test verifies that a Company Rep cannot edit an internship opportunity
REM after it has been approved by CC Staff. Edit should be disabled/rejected.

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

echo Testing edit disabled for approved internship opportunities...
(
REM CompanyRep creates an internship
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

echo 9

REM CCStaff approves the internship
echo 3
echo sng001
echo password

echo 2
echo I0001
echo A

echo 7

REM CompanyRep logs back in and tries to edit the approved internship
echo 2
echo 1
echo rep1
echo password

echo 6
echo I0001
echo New Title
echo New Description
echo Advanced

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

echo Test 16 completed.
pause
