@echo off
setlocal
set MAVEN_PROJECTBASEDIR=%~dp0
if not "%MAVEN_HOME%"=="" goto useMavenHome
if not "%M2_HOME%"=="" goto useM2Home
echo Maven wrapper bootstrap is not configured with a wrapper JAR in this starter.
echo Please use IntelliJ Maven or install Maven and run: mvn spring-boot:run
exit /b 1
:useMavenHome
"%MAVEN_HOME%\bin\mvn.cmd" %*
exit /b %ERRORLEVEL%
:useM2Home
"%M2_HOME%\bin\mvn.cmd" %*
exit /b %ERRORLEVEL%
