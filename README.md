# Arzen SMS Manager — Android Starter

A Kotlin + Jetpack Compose Android starter with a GitHub Actions APK build workflow.

## Current scope
- Android dashboard shell
- Local demo QA records (no real phone numbers)
- GitHub Actions debug APK build
- No provider credentials or network calls
- No Facebook account creation/verification automation
- No proxy-based platform automation

## Build on GitHub
1. Create a new **private** repository named `ArzenSMSManager`.
2. Upload/push the contents of this folder to the repository root.
3. Open **Actions** and enable workflows if GitHub asks.
4. Push to `main` or select **Android APK Build → Run workflow**.
5. Download `arzen-sms-manager-debug-apk` from the completed workflow's Artifacts section.

## Local build
Requires JDK 17, Android SDK 35, and Gradle 8.9:
```bash
gradle :app:assembleDebug
```

APK output:
`app/build/outputs/apk/debug/app-debug.apk`

## Security
Do not put API keys in Android source code, Git history, APK resources, or client-side settings.
