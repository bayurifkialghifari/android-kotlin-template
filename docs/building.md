# Building

## Requirements

- JDK 21 (the Android Studio JBR works)
- Android SDK with platform 36 and build-tools 36.0.0
- Gradle 8.14.3 (the wrapper is included)
- An Android 8.0+ (API 26+) device or emulator for testing

`local.properties` must point at the SDK (gitignored):

```properties
sdk.dir=C\:\\Users\\you\\AppData\\Local\\Android\\Sdk
```

## Debug build

PowerShell:

```powershell
$env:JAVA_HOME = "C:\Program Files\Android\Android Studio\jbr"
.\gradlew.bat testDebugUnitTest lintDebug assembleDebug
adb install -r app\build\outputs\apk\debug\app-debug.apk
```

Bash:

```bash
export JAVA_HOME=/path/to/jdk-21
./gradlew testDebugUnitTest lintDebug assembleDebug
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

Some MIUI/HyperOS builds reject streamed installs with `INSTALL_FAILED_USER_RESTRICTED`. Push the APK and install it with `pm`:

```bash
adb push app/build/outputs/apk/debug/app-debug.apk /data/local/tmp/app.apk
adb shell pm install -r -t /data/local/tmp/app.apk
```

## Tests

```bash
./gradlew testDebugUnitTest
```

The HTML report is written to `app/build/reports/tests/testDebugUnitTest/index.html`.

## Release build

Create `keystore.properties` in the project root (gitignored):

```properties
storeFile=keystore/release.jks
storePassword=...
keyAlias=my-app
keyPassword=...
```

Then:

```bash
./gradlew assembleRelease
```

`app/build.gradle.kts` reads `keystore.properties` from the project root. If any of the four values is missing, the release build is unsigned. CI passes the same values as `APP_*` environment variables, so local and CI APKs use the same certificate. See `.github/workflows/release.yml`.

### Version overrides

The defaults live in `app/build.gradle.kts` (`0.1.0` / `100`). A release run can override them:

```bash
./gradlew assembleRelease -PappVersionName=1.2.3 -PappVersionCode=10203
```

The release workflow derives both values from the pushed `vX.Y.Z` tag.

### Generate a keystore

```bash
keytool -genkeypair -v \
  -keystore keystore/release.jks \
  -alias my-app \
  -keyalg RSA -keysize 4096 -validity 10000 \
  -storetype PKCS12 -storepass "$STORE_PASSWORD" -keypass "$STORE_PASSWORD" \
  -dname "CN=AppTemplate, OU=Mobile, O=Karuhun Developer, L=Jakarta, C=ID"
```

Verify a signed APK:

```bash
# Linux or macOS
"$ANDROID_HOME/build-tools/36.0.0/apksigner" verify --print-certs \
  app/build/outputs/apk/release/app-release.apk

# Windows
& "$env:ANDROID_HOME\build-tools\36.0.0\apksigner.bat" verify --print-certs `
  app\build\outputs\apk\release\app-release.apk
```

## CI Signing Secrets

Set these four GitHub repository secrets when enabling signed releases:

| Secret | Value |
| --- | --- |
| `KEYSTORE_BASE64` | Base64 of the keystore file |
| `KEYSTORE_PASSWORD` | Keystore password |
| `KEY_ALIAS` | Key alias |
| `KEY_PASSWORD` | Key password |

Never commit `keystore/`, `keystore.properties`, or `*.b64` files.
