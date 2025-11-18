@echo off
REM Test 25: Student Application Limit
REM This test verifies that a student can apply for up to 3 internships
REM and the 4th application attempt is rejected with a max limit error.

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

echo Testing Student application limits...
(
REM CompanyRep creates first 2 internships
echo 2
echo 1
echo rep1
echo password

echo 1
echo Internship 1
echo Test internship 1
echo Basic
echo Computer Science
echo 2025-11-18
echo 2026-12-31
echo 2

echo 9

REM CCStaff approves first internship
echo 3
echo sng001
echo password

echo 2
echo I0001
echo A

echo 7

REM CompanyRep creates second internship
echo 2
echo 1
echo rep1
echo password

echo 1
echo Internship 2
echo Test internship 2
echo Basic
echo Computer Science
echo 2025-11-18
echo 2026-12-31
echo 2

echo 9

REM CCStaff approves second internship
echo 3
echo sng001
echo password

echo 2
echo I0002
echo A

echo 7

REM CompanyRep creates third internship
echo 2
echo 1
echo rep1
echo password

echo 1
echo Internship 3
echo Test internship 3
echo Basic
echo Computer Science
echo 2025-11-18
echo 2026-12-31
echo 2

echo 9

REM CCStaff approves third internship
echo 3
echo sng001
echo password

echo 2
echo I0003
echo A

echo 7

REM CompanyRep creates fourth internship
echo 2
echo 1
echo rep1
echo password

echo 1
echo Internship 4
echo Test internship 4
echo Basic
echo Computer Science
echo 2025-11-18
echo 2026-12-31
echo 2

echo 9

REM CCStaff approves fourth internship
echo 3
echo sng001
echo password

echo 2
echo I0004
echo A

echo 7

REM Now Student logs in and applies for internships
echo 1
echo U2310001A
echo password

REM Apply for 1st internship
echo 2
echo I0001

REM Apply for 2nd internship
echo 2
echo I0002

REM Apply for 3rd internship
echo 2
echo I0003

REM View applications (should show 3)
echo 3

REM Attempt to apply for 4th internship (should be rejected)
echo 2
echo I0004

REM View applications again (should still show 3)
echo 3

REM Logout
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

echo Test 25 completed.
pause
