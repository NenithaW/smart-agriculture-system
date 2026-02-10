@echo off
echo Compiling Smart Agri System...
if not exist "out" mkdir out
javac -d out -cp "src;lib/*" -sourcepath src src/com/smartagri/view/LoginUI.java
if %errorlevel% neq 0 (
    echo Compilation Failed!
    pause
    exit /b %errorlevel%
)
echo Compilation Successful!
pause
