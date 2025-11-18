@echo off
REM Test 8: Viewing Application Status after Visibility Toggle Off
REM This test resets data, creates a basic internship, student applies, then CompanyRep toggles visibility off, student views application details.

set "JAVA_HOME=%USERPROFILE%\.vscode\extensions\redhat.java-1.47.0-win32-x64\jre\21.0.8-win32-x86_64"
set "PATH=%JAVA_HOME%\bin;%PATH%"

REM reset accounts to baseline for deterministic IDs
call "%~dp0test_reset.bat"
REM reset accounts to baseline for deterministic IDs

REM remove existing internships and applications so IDs are predictable
del /Q data\internships.csv >nul 2>&1
del /Q data\applications.csv >nul 2>&1

echo Compiling Java files...
javac *.java
if errorlevel 1 (
    echo Compilation failed!
    exit /b 1
)
echo Compilation successful!

echo Creating Basic CS internship...
(echo 2
echo 1
echo rep1
echo password
echo 1
echo Viewable Internship
echo desc
echo Basic
echo Computer Science
echo 2025-11-18
echo 2026-12-31
echo 2
echo 9

REM Approve newly created internship via CCStaff
echo 3
echo sng001
echo password
echo 2
echo I0001
echo A
echo 7

REM Student U2310001A applies to I0001
echo 1
echo U2310001A
echo password
echo 2
echo I0001
echo 7

REM CompanyRep toggles visibility off for I0001
echo 2
echo 1
echo rep1
echo password
echo 5
echo I0001
echo 9

REM Student logs in and views my applications
echo 1
echo U2310001A
echo password
echo 3
echo 7

echo 4)>test_input.txt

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

echo Test 8 completed.
pause
echo Data Science ^& AI
