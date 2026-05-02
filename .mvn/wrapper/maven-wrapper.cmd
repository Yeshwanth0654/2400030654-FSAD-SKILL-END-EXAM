@echo off
setlocal
set MVNW_DIR=%~dp0
set MVNW_PROJECTBASEDIR=%MVNW_DIR%\..\..
set MVNW_WRAPPER_JAR=%MVNW_PROJECTBASEDIR%\.mvn\wrapper\maven-wrapper.jar
if not exist "%MVNW_WRAPPER_JAR%" (
  echo Maven wrapper jar not found: %MVNW_WRAPPER_JAR%
  exit /b 1
)
set MAVEN_PROJECTBASEDIR=%MVNW_PROJECTBASEDIR:~0,-1%
if defined JAVA_HOME (
  "%JAVA_HOME%\bin\java" -Dmaven.multiModuleProjectDirectory="%MAVEN_PROJECTBASEDIR%" -cp "%MVNW_WRAPPER_JAR%" org.apache.maven.wrapper.MavenWrapperMain %*
) else (
  java -Dmaven.multiModuleProjectDirectory="%MAVEN_PROJECTBASEDIR%" -cp "%MVNW_WRAPPER_JAR%" org.apache.maven.wrapper.MavenWrapperMain %*
)
