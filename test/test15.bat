@echo off
REM Test 15: Internship Visibility Toggle
REM This test verifies that a Company Rep can create an internship, toggle its visibility off,
REM and view the list of their created opportunities with correct visibility status.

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

echo Testing internship visibility toggle...
(
REM CompanyRep logs in and creates an internship
echo 2
echo 1
echo rep1
echo password

echo 1
echo Backend Development Internship
echo Build scalable REST APIs and microservices
echo Intermediate
echo Computer Science
echo 2025-11-18
echo 2026-03-31
echo 4

REM Toggle visibility off for the created internship
echo 5
echo I0001

REM View their created opportunities to verify visibility is toggled
echo 2

REM Toggle visibility back on
echo 5
echo I0001

REM View their created opportunities to verify visibility is toggled back on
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

echo Test 15 completed.
pause
