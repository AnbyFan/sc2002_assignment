@echo off
REM Test 27: CompanyRep Application Approval with Limited Slots
REM This test verifies that a CompanyRep can approve applications
REM and the slot counter updates correctly based on the available slots.

REM reset accounts to baseline for deterministic flow
call "%~dp0test_reset.bat"

REM remove existing internships and applications for a clean state
del /Q data\internships.csv >nul 2>&1
del /Q data\applications.csv >nul 2>&1

set "JAVA_HOME=%USERPROFILE%\.vscode\extensions\redhat.java-1.47.0-win32-x64\jre\21.0.8-win32-x86_64"
set "PATH=%JAVA_HOME%\bin;%PATH%"

echo Compiling Java files...
javac *.java
if errorlevel 1 (
    echo Compilation failed!
    exit /b 1
)
echo Compilation successful!

echo Testing CompanyRep approval with limited slots...
(
REM CompanyRep creates internship with 2 slots
echo 2
echo 1
echo rep1
echo password

echo 1
echo Limited Slots Internship
echo Only 2 slots available
echo Basic
echo Computer Science
echo 2025-11-18
echo 2026-12-31
echo 2

echo 9

REM CCStaff approves the internship
echo 3
echo sng001
echo password

echo 2
echo I0001
echo A

echo 7

REM Student 1 applies
echo 1
echo U2310001A
echo password

echo 2
echo I0001

echo 9

REM Student 2 applies
echo 1
echo U2310002B
echo password

echo 2
echo I0001

echo 9

REM Student 3 applies
echo 1
echo U2310005E
echo password

echo 2
echo I0001

echo 9

REM CompanyRep views applications and approves one
echo 2
echo 1
echo rep1
echo password

echo 4
echo I0001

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

echo Test 27 completed.
pause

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

echo Test 27 completed.
pause
