@echo off
echo Compiling Java files...
javac -cp "lib/h2-2.2.224.jar;src" src/*.java

if %errorlevel% neq 0 (
    echo Compilation failed!
    pause
    exit /b %errorlevel%
)

echo.
echo Starting Library Management System...
echo.
java -cp "lib/h2-2.2.224.jar;src" Main

pause
