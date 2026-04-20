# Lab3 Android Project

This folder contains a simple Android app scaffold for the Lab 3 work.

## Open in Android Studio

1. Open Android Studio.
2. Choose **Open**.
3. Select this folder: `/Users/tom/Desktop/In Class`
4. Let Android Studio sync the Gradle project.

## Build and Run

### In Android Studio

1. Wait for Gradle sync to finish.
2. Create or start an emulator, or connect a device with USB debugging enabled.
3. Click **Run** on the `app` configuration.

### From the terminal

Use Android Studio's bundled JBR for the safest Gradle runtime:

```bash
cd "/Users/tom/Desktop/In Class"
JAVA_HOME="/Applications/Android Studio.app/Contents/jbr/Contents/Home" ./gradlew assembleDebug
```

The debug APK will be created under `app/build/outputs/apk/debug/`.

## Notes

- The project uses Java source files, not Kotlin.
- `local.properties` was created from the detected Android SDK path on this machine.
- This scaffold only prepares the environment. The lab exercises have not been implemented yet.
