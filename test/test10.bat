@echo off
REM Test 10: Application Status After CompanyRep Approval Decision
REM This test has 2 students apply for the same internship, CompanyRep approves one, 
REM then the rejected student views their applications list.

REM reset accounts to baseline for deterministic IDs
call "%~dp0test_reset.bat"

REM remove existing internships and applications for deterministic flow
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

echo Creating one internship and testing multiple student applications...
(
REM CompanyRep creates 1 internship
echo 2
echo 1
echo rep1
echo password
echo 1
echo Test Internship
echo Single test internship
echo Basic
echo Computer Science
echo 2025-11-18
echo 2026-12-31
echo 1
echo 9

REM CCStaff approves the internship
echo 3
echo sng001
echo password
echo 2
echo I0001
echo A
echo 7

REM Student 1 (U2310001A) applies
echo 1
echo U2310001A
echo password
echo 2
echo I0001
echo 7

REM Student 1 views their applications
echo 1
echo U2310001A
echo password
echo 3
echo 7

REM Student 2 (U2310005E) applies to same internship
echo 1
echo U2310005E
echo password
echo 2
echo I0001
echo 7

REM Student 2 views their applications
echo 1
echo U2310005E
echo password
echo 3
echo 7

REM CompanyRep approves Student 1's application (A0001)
echo 2
echo 1
echo rep1
echo password
echo 4
echo A0001
echo A
echo 9

REM Student 2 logs in and views their applications (should be Pending)
echo 1
echo U2310005E
echo password
echo 3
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

echo Test 10 completed.
pause
