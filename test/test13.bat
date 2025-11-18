@echo off
REM Test 13: Company Representative Internship Opportunity Creation Limits
REM This test verifies that CompanyReps can create up to 5 internship opportunities
REM and the 6th creation attempt is rejected with a max limit error.

REM reset accounts to baseline for deterministic flow
call "%~dp0test_reset.bat"

REM remove existing internships for a clean state
del /Q data\internships.csv >nul 2>&1

set "JAVA_HOME=%USERPROFILE%\.vscode\extensions\redhat.java-1.47.0-win32-x64\jre\21.0.8-win32-x86_64"
set "PATH=%JAVA_HOME%\bin;%PATH%"

echo Compiling Java files...
javac *.java
if errorlevel 1 (
    echo Compilation failed!
    exit /b 1
)
echo Compilation successful!

echo Testing CompanyRep internship creation limits...
(
REM CompanyRep logs in
echo 2
echo 1
echo rep1
echo password

REM Create 1st internship
echo 1
echo Internship 1
echo First internship
echo Basic
echo Computer Science
echo 2025-11-18
echo 2026-12-31
echo 2

REM Create 2nd internship
echo 1
echo Internship 2
echo Second internship
echo Intermediate
echo Computer Science
echo 2025-11-18
echo 2026-12-31
echo 2

REM Create 3rd internship
echo 1
echo Internship 3
echo Third internship
echo Advanced
echo Computer Science
echo 2025-11-18
echo 2026-12-31
echo 2

REM Create 4th internship
echo 1
echo Internship 4
echo Fourth internship
echo Basic
echo Computer Science
echo 2025-11-18
echo 2026-12-31
echo 3

REM Create 5th internship
echo 1
echo Internship 5
echo Fifth internship
echo Intermediate
echo Computer Science
echo 2025-11-18
echo 2026-12-31
echo 1

REM Attempt to create 6th internship (should be rejected)
echo 1
echo Internship 6
echo This should fail - maximum reached
echo Basic
echo Computer Science
echo 2025-11-18
echo 2026-12-31
echo 2

REM View all internships to verify only 5 exist
echo 2
echo 9

REM Quit application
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

echo Test 13 completed.
pause
