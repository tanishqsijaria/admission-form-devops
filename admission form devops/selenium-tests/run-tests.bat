@echo off
REM ============================================================
REM Symbiosis Admission Form - Selenium Test Runner
REM Run this script to execute all Selenium tests
REM ============================================================

SETLOCAL ENABLEDELAYEDEXPANSION

echo.
echo ╔════════════════════════════════════════════════════════╗
echo ║   SYMBIOSIS ADMISSION FORM - SELENIUM TEST RUNNER      ║
echo ╚════════════════════════════════════════════════════════╝
echo.

REM Check if Maven is installed
echo [*] Checking for Maven installation...
mvn -version >nul 2>&1
if %ERRORLEVEL% NEQ 0 (
    echo.
    echo [ERROR] Maven is not installed or not in PATH!
    echo.
    echo Please install Maven:
    echo   1. Download from: https://maven.apache.org/download.cgi
    echo   2. Extract to: C:\Program Files\Maven
    echo   3. Add to PATH: C:\Program Files\Maven\bin
    echo   4. Restart this script
    echo.
    pause
    exit /b 1
)
echo [OK] Maven found!
echo.

REM Check if Java is installed
echo [*] Checking for Java installation...
java -version >nul 2>&1
if %ERRORLEVEL% NEQ 0 (
    echo.
    echo [ERROR] Java is not installed or not in PATH!
    echo.
    echo Please install Java JDK 11 or higher:
    echo   1. Download from: https://www.oracle.com/java/technologies/downloads/
    echo   2. Install JDK 11 or higher
    echo   3. Add JAVA_HOME environment variable
    echo   4. Restart this script
    echo.
    pause
    exit /b 1
)
echo [OK] Java found!
echo.

REM Display menu
echo ============================================================
echo Available Test Options:
echo ============================================================
echo.
echo 1. Run ALL tests
echo 2. Run only Positive Test (Valid Submission)
echo 3. Run only Negative Test 1 (Invalid Email)
echo 4. Run only Negative Test 2 (Mismatch Password)
echo 5. Run only Reset Button Test
echo 6. Clean and rebuild project
echo 7. View test reports
echo 8. Exit
echo.

set /p choice="Enter your choice (1-8): "

cls
echo.

if "%choice%"=="1" goto run_all_tests
if "%choice%"=="2" goto run_positive_test
if "%choice%"=="3" goto run_negative_email_test
if "%choice%"=="4" goto run_negative_password_test
if "%choice%"=="5" goto run_reset_test
if "%choice%"=="6" goto clean_build
if "%choice%"=="7" goto view_reports
if "%choice%"=="8" goto exit_script
echo [ERROR] Invalid choice! Please enter a number between 1 and 8.
pause
exit /b 1

:run_all_tests
echo ╔════════════════════════════════════════════════════════╗
echo ║              Running ALL TESTS                         ║
echo ╚════════════════════════════════════════════════════════╝
echo.
mvn test
if %ERRORLEVEL% EQU 0 (
    echo.
    echo ✓✓✓ ALL TESTS PASSED ✓✓✓
) else (
    echo.
    echo ✗✗✗ SOME TESTS FAILED ✗✗✗
)
echo.
pause
goto end

:run_positive_test
echo ╔════════════════════════════════════════════════════════╗
echo ║         Running POSITIVE TEST                          ║
echo ║     (Valid Form Submission)                            ║
echo ╚════════════════════════════════════════════════════════╝
echo.
mvn test -Dtest=TestForm#testPositiveFormSubmission
echo.
pause
goto end

:run_negative_email_test
echo ╔════════════════════════════════════════════════════════╗
echo ║         Running NEGATIVE TEST 1                        ║
echo ║     (Invalid Email Validation)                         ║
echo ╚════════════════════════════════════════════════════════╝
echo.
mvn test -Dtest=TestForm#testNegativeFormSubmissionInvalidEmail
echo.
pause
goto end

:run_negative_password_test
echo ╔════════════════════════════════════════════════════════╗
echo ║         Running NEGATIVE TEST 2                        ║
echo ║     (Mismatched Password Validation)                   ║
echo ╚════════════════════════════════════════════════════════╝
echo.
mvn test -Dtest=TestForm#testNegativeFormSubmissionMismatchedPassword
echo.
pause
goto end

:run_reset_test
echo ╔════════════════════════════════════════════════════════╗
echo ║         Running RESET BUTTON TEST                      ║
echo ╚════════════════════════════════════════════════════════╝
echo.
mvn test -Dtest=TestForm#testResetButtonFunctionality
echo.
pause
goto end

:clean_build
echo ╔════════════════════════════════════════════════════════╗
echo ║         Cleaning and Rebuilding Project               ║
echo ╚════════════════════════════════════════════════════════╝
echo.
mvn clean install
if %ERRORLEVEL% EQU 0 (
    echo.
    echo ✓ Build completed successfully!
) else (
    echo.
    echo ✗ Build failed! Check errors above.
)
echo.
pause
goto end

:view_reports
echo ╔════════════════════════════════════════════════════════╗
echo ║         Opening Test Reports                           ║
echo ╚════════════════════════════════════════════════════════╝
echo.
if exist "target\surefire-reports\index.html" (
    start "" "target\surefire-reports\index.html"
    echo [OK] Opening test report in browser...
) else (
    echo.
    echo [ERROR] Test report not found!
    echo Run tests first: mvn test
    echo.
    pause
    goto end
)
pause
goto end

:exit_script
echo Thank you for running the tests!
echo.
exit /b 0

:end
echo.
pause
exit /b 0
