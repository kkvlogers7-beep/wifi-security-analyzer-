@echo off
setlocal

set "MAVEN_CMD=mvn"
where mvn >nul 2>nul
if %errorlevel% neq 0 (
    set "MAVEN_CMD=C:\Program Files\JetBrains\IntelliJ IDEA 2026.1.1\plugins\maven\lib\maven3\bin\mvn.cmd"
)

if not exist "%MAVEN_CMD%" if /I not "%MAVEN_CMD%"=="mvn" (
    echo Maven was not found on PATH and IntelliJ bundled Maven was not found.
    echo Install Maven or run the project from IntelliJ IDEA.
    exit /b 1
)

"%MAVEN_CMD%" spring-boot:run
