# PSP-PROJECT Android port

This directory contains the first Android application foundation for the existing JPCSP2C codebase.

## Stage 1 scope

- Android Gradle application project.
- Kotlin launcher activity.
- Android NDK CMake shared library for `arm64-v8a`.
- JNI smoke-test endpoint proving that the Kotlin activity can call native C++.

**This is not yet a PSP emulator.** The existing desktop C++ source has not been connected to this Android shell. In particular, the Windows/Visual Studio and desktop GUI dependencies still need to be separated or replaced before the emulator core can be built on Android.

## Build

Requires JDK 17, Gradle 8.9, Android SDK platform 35, Android NDK 27.2.12479018, and CMake 3.22.1.

From this directory:

```sh
gradle assembleDebug
```

APK output:

```
app/build/outputs/apk/debug/app-debug.apk
```

The GitHub Actions workflow at `.github/workflows/android.yml` builds this project and uploads the debug APK when the required Android SDK components are available.
