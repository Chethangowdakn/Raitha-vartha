# Raitha Varta

Raitha Varta is an Android application built with Kotlin and Android Jetpack libraries. The app uses modern Android architecture and provides a mobile-first experience for users.

## Application details
- Package name: `com.raithavarta.app`
- Minimum SDK: `24`
- Target SDK: `35`
- Java/Kotlin target: `17`
- App entry point: `SplashActivity`
- Main screen: `MainActivity`

## Core features
- Hilt dependency injection
- Room for local persistence
- Retrofit + Moshi for REST API networking
- OkHttp logging interceptor
- WorkManager for background tasks
- Glide for image loading
- AndroidX Navigation and Lifecycle components
- View binding and data binding

## Permissions
The app may request the following permissions:
- `INTERNET`
- `POST_NOTIFICATIONS`
- `READ_MEDIA_IMAGES`
- `READ_EXTERNAL_STORAGE`
- `CAMERA`

## Build and run
From the repository root:

```bash
./gradlew clean assembleDebug
```

To install the debug build on a connected device:

```bash
./gradlew installDebug
```

## Notes
- The project is configured as a single-module Android application.
- This repository is ready for development in Android Studio.

## License
This repository is provided as-is.
