@echo off
REM Test 20: Company Rep Create, Edit, and Delete Pending Internship
REM This test verifies that a Company Rep can create, edit, and delete an internship
REM opportunity while it is in "Pending" state (before CC Staff approval).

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

echo Testing create, edit, and delete pending internship...
(
REM CompanyRep creates an internship
echo 2
echo 1
echo rep1
echo password

echo 1
echo Original Title
echo Original Description
echo Basic
echo Computer Science
echo 2025-11-18
echo 2026-12-31
echo 2

REM View the created internship to confirm it exists
echo 2

REM Edit the internship details
echo 6
echo I0001
echo Updated Title
echo Updated Description
echo Intermediate

REM View the internship again to confirm edits
echo 2

REM Delete the internship
echo 7
echo I0001
echo Y

REM Try to view internships again (should be empty after deletion)
echo 2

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

echo Test 20 completed.
pause
