# GPT VPN Android Client

A modern 2025-style Android VPN shell experience built with Jetpack Compose. The UI focuses on a single tap connect/disconnect flow, mandatory splash advertising, and privacy messaging that avoids collecting personal data.

## Features
- Full-screen, non-dismissible pre-roll ad experience before the main UI loads.
- Primary screen with a single Connect/Disconnect button, status badge, and privacy-first copy.
- Banner ad placeholders pinned to the top and bottom of the main screen for Google Ads integration.
- Overflow menu with Settings, About, and helpful link slots to keep navigation minimal.
- Material 3 theming with dark/light support and custom brand palette.

## Building
1. Ensure Android Studio Hedgehog or newer with Android Gradle Plugin 8.5 and JDK 17.
2. If `gradle/wrapper/gradle-wrapper.jar` is missing, run `gradle wrapper --gradle-version 8.7` once to regenerate it (requires Gradle installed locally). Network-restricted environments may need to vendor the wrapper JAR manually.
3. Build and install:
   ```bash
   ./gradlew assembleDebug
   ./gradlew installDebug
   ```

## Getting an APK to test
1. After `assembleDebug` completes successfully, the APK will be generated at `app/build/outputs/apk/debug/app-debug.apk`.
2. If you cannot download the Gradle wrapper JAR due to a restricted network (as in this environment), regenerate it on a machine with internet access using `gradle wrapper --gradle-version 8.7` and copy `gradle/wrapper/gradle-wrapper.jar` into this repository before running the build commands above.
