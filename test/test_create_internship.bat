@echo off
REM Test batch: create internship (CompanyRep), approve with CCStaff, verify as CompanyRep, then cleanup data.
REM Run from repository root using cmd.exe

set "JAVA_HOME=%USERPROFILE%\.vscode\extensions\redhat.java-1.47.0-win32-x64\jre\21.0.8-win32-x86_64"
set "PATH=%JAVA_HOME%\bin;%PATH%"

echo Compiling Java files...
javac *.java
if errorlevel 1 (
    echo Compilation failed!
    exit /b 1
)
echo Compilation successful!

echo Running internship create & approve scenario...

REM Create the test input: CompanyRep login -> create internship -> logout
REM CCStaff login -> approve internship (I0001 assumed) -> logout
REM CompanyRep login -> view my internships -> logout -> Quit
(echo 2
echo 1
echo rep1
echo password
echo 1
echo Test Internship
echo A short test description
echo Basic
echo Computer Science
echo 2025-11-18
echo 2026-12-31
echo 2
echo 9

REM Now CCStaff approves internship (assume ID I0001)
echo 3
echo sng001
echo password
echo 2
echo I0001
echo A
echo 7

REM CompanyRep logs back in to verify the internship is visible / approved and then logs out
echo 2
echo 1
echo rep1
echo password
echo 2
echo 9

echo 4)>test_input.txt

REM Run the test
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

echo Test completed, cleaning up.
REM Clean up internship data file so tests start fresh next time
echo Test completed.

echo Done
pause
