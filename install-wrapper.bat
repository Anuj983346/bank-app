@echo off
echo Installing Gradle wrapper files into gradle\wrapper\
if not exist gradle\wrapper mkdir gradle\wrapper

REM Try curl (Git for Windows includes curl)
for %%u in ("https://repo1.maven.org/maven2/org/gradle/gradle-wrapper/8.5/gradle-wrapper-8.5.jar" "https://repo1.maven.org/maven2/org/gradle/gradle-wrapper/8.4/gradle-wrapper-8.4.jar" "https://repo1.maven.org/maven2/org/gradle/gradle-wrapper/8.3/gradle-wrapper-8.3.jar") do (
  echo Trying %%~u
  curl -s -L %%~u -o gradle\wrapper\gradle-wrapper.jar 2>nul
  if exist gradle\wrapper\gradle-wrapper.jar goto downloaded
)

powershell -Command "Try { Invoke-WebRequest -Uri 'https://repo1.maven.org/maven2/org/gradle/gradle-wrapper/8.5/gradle-wrapper-8.5.jar' -OutFile 'gradle\\wrapper\\gradle-wrapper.jar' -UseBasicParsing; Write-Host 'Downloaded via PowerShell' } Catch { Write-Host 'PowerShell download failed' }"

:downloaded
if exist gradle\wrapper\gradle-wrapper.jar (
  echo gradle-wrapper.jar downloaded.
) else (
  echo Failed to download gradle-wrapper.jar. Please download manually from:
  echo https://repo1.maven.org/maven2/org/gradle/gradle-wrapper/8.5/gradle-wrapper-8.5.jar
)

REM Try to fetch gradle-wrapper.properties from Gradle GitHub; if that fails, create fallback.
powershell -Command "Try { Invoke-WebRequest -Uri 'https://raw.githubusercontent.com/gradle/gradle/master/gradle/wrapper/gradle-wrapper.properties' -OutFile 'gradle\\wrapper\\gradle-wrapper.properties' -UseBasicParsing; Write-Host 'Downloaded properties' } Catch { Write-Host 'Failed to fetch properties' }"

IF NOT EXIST gradle\wrapper\gradle-wrapper.properties (
  echo Creating fallback gradle-wrapper.properties
  > gradle\wrapper\gradle-wrapper.properties echo distributionBase=GRADLE_USER_HOME
  >> gradle\wrapper\gradle-wrapper.properties echo distributionPath=wrapper/dists
  >> gradle\wrapper\gradle-wrapper.properties echo distributionUrl=https\://services.gradle.org/distributions/gradle-8.5-bin.zip
  >> gradle\wrapper\gradle-wrapper.properties echo zipStoreBase=GRADLE_USER_HOME
  >> gradle\wrapper\gradle-wrapper.properties echo zipStorePath=wrapper/dists
)

echo.
echo Done. Now run:
echo    gradlew.bat -p backend bootRun
