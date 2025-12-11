#!/usr/bin/env sh
##############################################################################
## Gradle start up script for UN*X
## Generated minimal wrapper script. If this fails, run 'gradle wrapper' once
## on a machine that has Gradle installed to create proper wrapper files.
##############################################################################
DIRNAME=$(cd `dirname "$0"` && pwd)
# Execute the gradle wrapper jar if present; otherwise call system gradle
if [ -f "$DIRNAME/gradle/wrapper/gradle-wrapper.jar" ]; then
  java -jar "$DIRNAME/gradle/wrapper/gradle-wrapper.jar" "$@"
else
  gradle "$@"
fi
