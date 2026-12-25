# Xposedtest

Personal Android Xposed / LSPosed module collection (`com.qq.xposedtest`).

## Build Requirements
- JDK 17+
- Android SDK (`compileSdk 35`, `minSdk 26`, `targetSdk 35`)
- Gradle 8.11.1 (Wrapper included)

## Build
```bash
./gradlew :app:assembleDebug
```

For signed release builds, create a `keystore.properties` file in the project root (ignored by Git):
```properties
storeFile=../release.keystore
storePassword=YOUR_STORE_PASSWORD
keyAlias=YOUR_KEY_ALIAS
keyPassword=YOUR_KEY_PASSWORD
```
Then run:
```bash
./gradlew :app:assembleRelease
```
