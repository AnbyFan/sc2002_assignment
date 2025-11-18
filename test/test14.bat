@echo off
REM Test 14: Company Representative Internship Submission and Status Viewing
REM This test verifies that a CompanyRep can submit an internship opportunity
REM and then view its status.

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

echo Testing CompanyRep internship submission and status viewing...
(
REM CompanyRep logs in
echo 2
echo 1
echo rep1
echo password

REM Create internship
echo 1
echo Software Developer Internship
echo Develop web applications with our team
echo Basic
echo Computer Science
echo 2025-11-18
echo 2026-05-31
echo 5

REM View internship opportunities (to see status)
echo 2

REM Logout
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

echo Test 14 completed.
pause