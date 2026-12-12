# Bhutan AI — Android starter

This is the first Android UI prototype for Bhutan AI.

## Included
- Native Android app using Kotlin and Jetpack Compose
- Modern chat screen
- English / Dzongkha language selector
- ChatGPT / Gemini provider selector
- Message composer and demo chat bubbles

## Important current limitation
This starter is a UI prototype. It does **not** yet call ChatGPT or Gemini. The response is explicitly a demo message. Live AI requires a secure backend service.

## Build
1. Install Android Studio.
2. Open this folder as an existing Gradle project.
3. Use JDK 17 and install Android SDK 35.
4. Let Gradle sync, then run the `app` configuration on an emulator or Android phone.

## Next development tasks
1. Add a backend API that keeps provider keys on the server.
2. Add OpenAI Responses API and Gemini API adapters.
3. Add local chat persistence.
4. Integrate Dzongkha ASR/TTS and translation after testing service access, licensing, and quality.
5. Add image upload, privacy controls, rate limits, and release signing.

Never put OpenAI or Gemini secret API keys in the Android app or public source code.


## Build an APK from an Android phone with GitHub Actions
1. Create a new GitHub repository named `BhutanAI`.
2. Upload the contents of this project ZIP to the repository's `main` branch (include the hidden `.github` folder).
3. Open the repository's **Actions** tab and select **Build Bhutan AI APK**.
4. Tap **Run workflow** if the workflow has not started automatically.
5. When it finishes successfully, open the workflow run and download the `BhutanAI-debug-apk` artifact.
6. Extract the downloaded artifact ZIP and install `app-debug.apk` on your Android phone.

GitHub Actions usage may be subject to account limits. The APK is a debug/testing build, not a signed Play Store release.
