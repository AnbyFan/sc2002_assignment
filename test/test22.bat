@echo off
REM Test 22: Internship Visibility Controls Student View Access
REM This test verifies that when a company rep toggles internship visibility off,
REM students can no longer see the internship in their available internships list.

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

echo Testing internship visibility controls student view access...
(
REM CompanyRep creates an internship
echo 2
echo 1
echo rep1
echo password

echo 1
echo Python Developer Internship
echo Develop Python-based applications and tools
echo Basic
echo Computer Science
echo 2025-11-18
echo 2026-12-31
echo 4

echo 9

REM CCStaff approves the internship
echo 3
echo sng001
echo password

echo 2
echo I0001
echo A

echo 7

REM Student logs in and views available internships (should see I0001)
echo 1
echo U2310001A
echo password

echo 1

echo 7

REM CompanyRep toggles visibility off
echo 2
echo 1
echo rep1
echo password

echo 5
echo I0001

echo 9

REM Student logs back in and tries to view available internships (should NOT see I0001)
echo 1
echo U2310001A
echo password

echo 1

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

echo Test 22 completed.
pause
