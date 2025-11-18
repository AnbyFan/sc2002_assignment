@echo off
REM Test 7: Internship application eligibility (deterministic)
REM This test resets accounts and internship data, then creates three internships (Basic, Intermediate, Advanced), approves them and tests application eligibility.

REM Restore baseline accounts (students, reps, CCStaff)
call "%~dp0test_reset.bat"

REM remove existing internships and applications for deterministic IDs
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

echo Creating three internships: Basic CS, Intermediate CS, Advanced DS...
(echo 2
echo 1
echo rep1
echo password
echo 1
echo CS Basic Intern
echo Basic CS Internship for Year1-2
echo Basic
echo Computer Science
echo 2025-11-18
echo 2026-12-31
echo 2
echo 9

echo 2
echo 1
echo rep1
echo password
echo 1
echo CS Intermediate Intern
echo Intermediate CS Internship for Year3+
echo Intermediate
echo Computer Science
echo 2025-11-18
echo 2026-12-31
echo 2
echo 9

echo 2
echo 1
echo rep1
echo password
echo 1
echo DS Advanced Intern
echo Advanced DS Internship for senior students
echo Advanced
echo Data Science ^& AI
echo 2025-11-18
echo 2026-12-31
echo 2
echo 9

echo 3
echo sng001
echo password
echo 2
echo I0001
echo A
echo 7

echo 3
echo sng001
echo password
echo 2
echo I0002
echo A
echo 7

echo 3
echo sng001
echo password
echo 2
echo I0003
echo A
echo 7

echo Testing student applications...
REM Student U2310005E (Year 3 CS) should be able to apply for I0002 (Intermediate)
echo 1
echo U2310005E
echo password
echo 2
echo I0002
echo 7

REM Student U2310001A (Year 2 CS) should be able to apply for I0001 (Basic) but NOT for I0002 (Intermediate)
echo 1
echo U2310001A
echo password
echo 2
echo I0001
echo 7

REM Try to apply to the Intermediate for year 2 student (should be denied)
echo 1
echo U2310001A
echo password
echo 2
echo I0002
echo 7

REM Try to apply to the Advanced DS with a Year 3 CS student (should be denied by major)
echo 1
echo U2310005E
echo password
echo 2
echo I0003
echo 7

REM See my applications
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

echo Test 7 completed.
pause











































































































pauseecho Test 7 completed.)    )        echo Test file not found: %~1    ) else (        type "%~1" | java Main    if exist "%~1" () else (    del test_input.txt    type test_input.txt | java Mainif "%~1"=="" (echo 4)>test_input.txtecho 7echo I0002echo 2echo passwordecho U2310005Eecho 1^REM Student U2310005E (Year 3 CS) applies to I0002 -> should be allowedecho 7echo I0003echo 2echo I0002echo 2echo I0001echo 2echo passwordecho U2310001Aecho 1^REM Student U2310001A (Year 2 CS) tries to apply for I0001 (Allowed), I0002 (Disallowed by Year), I0003 (Wrong Major)echo 7echo Aecho I0003echo 2echo Aecho I0002echo 2echo Aecho I0001echo 2echo passwordecho sng001echo 3^REM Approve all internsecho 9echo 2echo 2026-12-31echo 2025-11-18echo Data Science & AIecho Advancedecho descecho DS Advanced Internshipecho 1echo passwordecho rep1echo 1echo 2REM Create Advanced DSecho 9echo 2echo 2026-12-31echo 2025-11-18echo Computer Scienceecho Intermediateecho descecho CS Intermediate Internshipecho 1echo passwordecho rep1echo 1echo 2REM Create Intermediate CSecho 9echo 2echo 2026-12-31echo 2025-11-18echo Computer Scienceecho Basicecho descecho CS Basic Internshipecho 1echo passwordecho rep1echo 1(echo 2echo Creating internships for eligibility test...echo Compilation successful!)    exit /b 1    echo Compilation failed!if errorlevel 1 (javac *.javaecho Compiling Java files...set "PATH=%JAVA_HOME%\bin;%PATH%"set "JAVA_HOME=%USERPROFILE%\.vscode\extensions\redhat.java-1.47.0-win32-x64\jre\21.0.8-win32-x86_64"REM Then approves them, and tests student application eligibility
