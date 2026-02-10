@echo off
setlocal
cd /d "%~dp0"

if not exist lib mkdir lib

echo.
echo ========================================================
echo   Downloading JasperReports Dependencies...
echo ========================================================
echo.

set "LIB_DIR=lib"

:download
powershell -Command "Write-Host 'Downloading %2...'; Invoke-WebRequest -Uri '%1' -OutFile '%LIB_DIR%\%2'"
exit /b

call :download "https://repo1.maven.org/maven2/net/sf/jasperreports/jasperreports/6.20.0/jasperreports-6.20.0.jar" "jasperreports-6.20.0.jar"
call :download "https://repo1.maven.org/maven2/com/lowagie/itext/2.1.7.js10/itext-2.1.7.js10.jar" "itext-2.1.7.js10.jar"
call :download "https://repo1.maven.org/maven2/commons-beanutils/commons-beanutils/1.9.4/commons-beanutils-1.9.4.jar" "commons-beanutils-1.9.4.jar"
call :download "https://repo1.maven.org/maven2/commons-collections/commons-collections/3.2.2/commons-collections-3.2.2.jar" "commons-collections-3.2.2.jar"
call :download "https://repo1.maven.org/maven2/commons-digester/commons-digester/2.1/commons-digester-2.1.jar" "commons-digester-2.1.jar"
call :download "https://repo1.maven.org/maven2/commons-logging/commons-logging/1.2/commons-logging-1.2.jar" "commons-logging-1.2.jar"
call :download "https://repo1.maven.org/maven2/org/apache/commons/commons-collections4/4.4/commons-collections4-4.4.jar" "commons-collections4-4.4.jar"

echo.
echo ========================================================
echo   Download Complete!
echo ========================================================
echo.
pause
