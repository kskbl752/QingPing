# 清屏 QingPing

Android 8.0+ prototype for accessibility-based ad UI handling.

## Build

Use Android Studio or run `gradle :app:assembleDebug` in an environment with Android SDK 35.

A GitHub Actions workflow is included at `.github/workflows/build-apk.yml`. Upload this project to a GitHub repository and run **Actions -> Build QingPing APK -> Run workflow**. The generated APK is available from the workflow's Artifacts section.

## First launch

Open the app and enable **清屏辅助服务** in Android Settings -> Accessibility. Android controls whether the service remains active; the app cannot guarantee survival after aggressive OEM task killing.
