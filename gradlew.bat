@echo off
rem Minimal gradlew.bat. If wrapper jar missing, ensure Gradle is installed or generate wrapper.
set DIRNAME=%~dp0
if exist "%DIRNAME%\gradle\wrapper\gradle-wrapper.jar" (
  java -jar "%DIRNAME%\gradle\wrapper\gradle-wrapper.jar" %*
) else (
  gradle %*
)
