# Gradle Wrapper Helper (for bank-complete-gradle)

This helper archive adds two scripts that will download the official Gradle wrapper JAR
and properties into the `gradle/wrapper` directory of your project so that `gradlew` and
`gradlew.bat` work without a system Gradle installation.

USAGE (one-time, after extracting into the project root):

On Windows (PowerShell or CMD):
1. Open Command Prompt in the project root (where gradlew.bat is).
2. Run:
   > install-wrapper.bat

On Git Bash / macOS / Linux:
1. Open terminal in the project root (where gradlew is).
2. Make the script executable and run:
   $ chmod +x install-wrapper.sh
   $ ./install-wrapper.sh

The scripts will:
- Create gradle/wrapper if missing
- Download `gradle-wrapper.properties` (matching Gradle 8.5)
- Download `gradle-wrapper.jar` from Maven Central if available
- Verify files and print instructions to run `./gradlew -p backend bootRun` (or `gradlew.bat` on Windows)

If the automatic download fails (network/blocking), the scripts will print the exact URLs to open in a browser and download manually.

IMPORTANT:
- These scripts require `curl` or `wget` (Git Bash on Windows generally has `curl`).
- If you prefer, you can run the install commands manually; see the printed messages.
