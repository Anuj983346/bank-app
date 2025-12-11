#!/usr/bin/env bash
set -e
echo "Installing Gradle wrapper files into gradle/wrapper/ ..."

mkdir -p gradle/wrapper

# URLs (Maven Central) - try a few likely artifact coordinates
JAR_URLS=(
  "https://repo1.maven.org/maven2/org/gradle/gradle-wrapper/8.5/gradle-wrapper-8.5.jar"
  "https://repo1.maven.org/maven2/org/gradle/gradle-wrapper/8.4/gradle-wrapper-8.4.jar"
  "https://repo1.maven.org/maven2/org/gradle/gradle-wrapper/8.3/gradle-wrapper-8.3.jar"
)

PROPS_URL="https://raw.githubusercontent.com/gradle/gradle/master/gradle/wrapper/gradle-wrapper.properties"

# Try downloading jar
for url in "${JAR_URLS[@]}"; do
  echo "Trying: $url"
  if command -v curl >/dev/null 2>&1; then
    curl -fsSL "$url" -o gradle/wrapper/gradle-wrapper.jar && { echo "Downloaded jar from $url"; break; }
  elif command -v wget >/dev/null 2>&1; then
    wget -qO gradle/wrapper/gradle-wrapper.jar "$url" && { echo "Downloaded jar from $url"; break; }
  else
    echo "curl or wget required. Please install one or download gradle-wrapper.jar manually."
    exit 1
  fi
done

# Download properties (best-effort from Gradle project)
echo "Downloading gradle-wrapper.properties ..."
if command -v curl >/dev/null 2>&1; then
  curl -fsSL "$PROPS_URL" -o gradle/wrapper/gradle-wrapper.properties || true
elif command -v wget >/dev/null 2>&1; then
  wget -qO gradle/wrapper/gradle-wrapper.properties "$PROPS_URL" || true
fi

# If properties not fetched, write a basic properties file pointing to gradle-8.5 distribution
if [ ! -s gradle/wrapper/gradle-wrapper.properties ]; then
  cat > gradle/wrapper/gradle-wrapper.properties <<'EOF'
distributionBase=GRADLE_USER_HOME
distributionPath=wrapper/dists
distributionUrl=https\://services.gradle.org/distributions/gradle-8.5-bin.zip
zipStoreBase=GRADLE_USER_HOME
zipStorePath=wrapper/dists
EOF
  echo "Wrote fallback gradle-wrapper.properties"
fi

echo "Done. Files in gradle/wrapper/:"
ls -la gradle/wrapper || true
echo ""
echo "Now run:"
echo "  ./gradlew -p backend bootRun"
echo "or on Windows CMD:"
echo "  cmd.exe /c gradlew.bat -p backend bootRun"
