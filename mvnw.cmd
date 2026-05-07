@echo off
REM Simple Maven wrapper for Windows
REM This script assumes Maven is installed or will guide the user to install it

if "%MAVEN_HOME%" == "" (
    echo MAVEN_HOME is not set. Please install Maven and set MAVEN_HOME environment variable.
    echo You can download Maven from: https://maven.apache.org/download.cgi
    echo.
    echo Alternatively, you can use a Maven wrapper JAR, but for simplicity, let's assume Maven is installed.
    pause
    exit /b 1
)

if not exist "%MAVEN_HOME%\bin\mvn.cmd" (
    echo Maven executable not found at %MAVEN_HOME%\bin\mvn.cmd
    echo Please check your MAVEN_HOME setting.
    pause
    exit /b 1
)

REM Run Maven with all passed arguments
"%MAVEN_HOME%\bin\mvn.cmd" %*