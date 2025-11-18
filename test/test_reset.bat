@echo off
REM Resets account CSVs by copying from backup to accounts folder.
REM Usage: run from repository root or call from the test/ folder.
REM This script overwrites account files; use with caution.

REM Move to repository root (one level up from test folder)
pushd "%~dp0.."

if not exist "backup\CCStaffAccounts.csv" (
    echo Backup file missing: backup\CCStaffAccounts.csv
    popd
    exit /b 1
)

if not exist "backup\CompRepAccounts.csv" (
    echo Backup file missing: backup\CompRepAccounts.csv
    popd
    exit /b 1
)

if not exist "backup\studentAccounts.csv" (
    echo Backup file missing: backup\studentAccounts.csv
    popd
    exit /b 1
)

if not exist "accounts" (
    echo Creating accounts folder...
    md accounts
)

echo Overwriting account files from backup...
xcopy /Y /Q "backup\CCStaffAccounts.csv" "accounts\" >nul
xcopy /Y /Q "backup\CompRepAccounts.csv" "accounts\" >nul
xcopy /Y /Q "backup\studentAccounts.csv" "accounts\" >nul

if %ERRORLEVEL% EQU 0 (
    echo Reset complete: backup files copied to accounts\
) else (
    echo Reset finished with errors.
)

popd
exit /b 0
