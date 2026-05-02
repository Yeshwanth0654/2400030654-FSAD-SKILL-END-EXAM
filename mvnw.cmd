@echo off
setlocal
set SCRIPT_DIR=%~dp0
set MAVEN_PROJECTBASEDIR=%SCRIPT_DIR%
"%MAVEN_PROJECTBASEDIR%\.mvn\wrapper\maven-wrapper.cmd" %*
