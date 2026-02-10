@echo off
setlocal
cd /d "%~dp0"

if not exist lib mkdir lib

echo.
echo ========================================================
echo   Downloading Required Dependencies...
echo ========================================================
echo.

set "MYSQL_URL=https://repo1.maven.org/maven2/com/mysql/mysql-connector-j/8.3.0/mysql-connector-j-8.3.0.jar"
set "MYSQL_JAR=lib\mysql-connector-j-8.3.0.jar"

if exist "%MYSQL_JAR%" (
    echo [OK] MySQL Connector already exists.
) else (
    echo [Downloading] MySQL Connector J...
    powershell -Command "Invoke-WebRequest -Uri '%MYSQL_URL%' -OutFile '%MYSQL_JAR%'"
    if exist "%MYSQL_JAR%" (
        echo [SUCCESS] Download complete.
    ) else (
        echo [ERROR] Failed to download MySQL Connector. Please check internet connection.
    )
)

echo.
echo ========================================================
echo   Installation Complete!
echo ========================================================
echo.
echo Please restart the application using run.bat
echo.
pause
