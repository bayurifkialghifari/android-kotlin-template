# AGENTS.md

> **TEMPLATE PROJECT — READ FIRST!**  
> This repository (`android-kotlin-template`) is a **reusable Android Kotlin + Jetpack Compose template project**, distilled from the architecture and engineering rules of [`cameratranslate`](https://github.com/bayurifkialghifari/cameratranslate) and [`teddyguard`](https://github.com/bayurifkialghifari/teddyguard).
>
> **If you are starting a new app from this template:**
> 1. Recognize immediately that all placeholder names (`AppTemplate`, `com.karuhundeveloper.template`, `AppMode`, `ActivityLog` demo controls, `TODO(template)` markers) belong to the **starter scaffold**, not the final product.
> 2. Before implementing product features, adapt the template using the **New Project Checklist** below so code and docs match the app the user wants to build.
> 3. **Immediately update [DESIGN.md](DESIGN.md), [PRD.md](PRD.md), [CHANGELOG.md](CHANGELOG.md), [README.md](README.md), and this `AGENTS.md`** to reflect the real project (architecture, data flow, persistence, brand accent, screens, permissions, limitations, and release history), and remove the template notices once adapted.

---

## New Project Checklist (First-Run Adaptation)

When a user starts a new project from this template, confirm/gather the target details (name, package ID, GitHub repo, brand accent color, core features, required permissions) and update:

- [ ] `settings.gradle.kts` — rename `rootProject.name`.
- [ ] `app/build.gradle.kts` — update `namespace`, `applicationId`, default `appVersionName`/`appVersionCode`, and optional `APP_*` signing env prefixes.
- [ ] Package directory & imports — rename `com.karuhundeveloper.template` across `app/src/main/java/` and `app/src/test/java/`.
- [ ] `app/src/main/AndroidManifest.xml` — rename `.TemplateApp`, `Theme.AppTemplate`, and add **only** the permissions the new app truly needs.
- [ ] `app/src/main/res/values/themes.xml` & `values-night/themes.xml` — rename `Theme.AppTemplate` and match background colors.
- [ ] `app/src/main/res/values/strings.xml` & `values-in/strings.xml` — update `app_name`, taglines, `github_url`, and replace starter copy in **both** English and Indonesian.
- [ ] `ui/theme/Theme.kt` — pick a single distinct brand accent color (no generic SaaS blue) on the matte neutral base.
- [ ] `ui/Components.kt` (`AppMark`) & `res/drawable/ic_launcher_*.xml` — replace placeholder mark with the project's brand icon.
- [ ] `core/Prefs.kt` — rename `app_template_prefs`.
- [ ] `.github/workflows/ci.yml` & `release.yml` — rename `app-template` artifact prefix, release title, and signing env var names if changed.
- [ ] `AGENTS.md`, `PRD.md`, `DESIGN.md`, `CHANGELOG.md`, `README.md` — replace template placeholders with real project details and remove the template notice.
- [ ] Search for `TODO(template)` across the repo to ensure nothing was missed.

---

## Build and test

Windows PowerShell:

```powershell
$env:JAVA_HOME = "C:\Program Files\Android\Android Studio\jbr"
.\gradlew.bat testDebugUnitTest lintDebug assembleDebug
```

Linux / macOS:

```bash
export JAVA_HOME=/path/to/jdk-21
./gradlew testDebugUnitTest lintDebug assembleDebug
```

- `local.properties` is required and gitignored (must define `sdk.dir`).
- Compile SDK and target SDK are **36**; min SDK is **26**; JVM target is **17**.
- `testDebugUnitTest` must pass before any commit touching `engine/`.
- Run `lintDebug` whenever touching the manifest, resources, or permissions.

## Architecture rules

- Keep everything under `engine/` **strictly free of Android imports** so it stays fast and unit-testable on the JVM.
- Keep external SDK/platform dependencies behind thin interfaces so backends can be swapped or faked in tests.
- Heavy I/O, network, media, or packet work belongs off the main thread (background coroutine dispatchers or dedicated executors).
- `AppState` is the process-global `StateFlow` single source of truth shared across screens (and optional services/tiles). Keep business logic out of composables.
- Put every user-facing string in **both** `res/values/strings.xml` (English) and `res/values-in/strings.xml` (Indonesian).
- If adding a camera, VPN, or foreground service, stop/clean up resources cleanly in lifecycle callbacks (`onStop()` / explicit stop intent action).

## Persistence & privacy rules

- Store lightweight settings/preferences in `SharedPreferences` via `core/Prefs.kt`.
- Keep session activity logs (`core/ActivityLog.kt`) **in memory only** — never persist captured user content or browsing/session history to disk unless explicitly required by the product and documented in `DESIGN.md`.
- No analytics, telemetry, accounts, or remote crash uploading without an explicit product decision.
- Do not add a database without documenting it in `DESIGN.md`.

## Product & visual honesty rules

- Never fabricate metrics, counts, latency, FPS, progress, or status states. Surface real measured state or honest empty/unavailable states.
- State limitations clearly in the UI and `README.md`.
- No decorative gradients, fake charts, or unnecessary looping animations.
- Use a calm matte stone/obsidian neutral base with a **single** distinct accent color (no generic SaaS blue).
- Verify both **light and dark** themes and both **English and Indonesian** locales.

## Testing on a device

```bash
adb install -r app/build/outputs/apk/debug/app-debug.apk
adb shell am start -n com.karuhundeveloper.template/.MainActivity
```

On MIUI/HyperOS, streamed installs may fail with `INSTALL_FAILED_USER_RESTRICTED`. Push and install instead:

```bash
adb push app/build/outputs/apk/debug/app-debug.apk /data/local/tmp/app.apk
adb shell pm install -r -t /data/local/tmp/app.apk
```

## Release process

- Version defaults live in `app/build.gradle.kts`.
- CI overrides them from the tag: `v1.2.3` becomes `versionName = 1.2.3` and `versionCode = 10203`.
- Pushing a `v*` tag runs `.github/workflows/release.yml`, builds a signed APK when the four signing secrets exist (`KEYSTORE_BASE64`, `KEYSTORE_PASSWORD`, `KEY_ALIAS`, `KEY_PASSWORD`), or falls back to a debug APK.
- Update `CHANGELOG.md` and version defaults before tagging.
- Never commit `keystore/`, `keystore.properties`, or Base64 keystores (`*.b64`).

## Style & git workflow

- Kotlin official code style, 4-space indent, trailing commas in multi-line argument lists.
- Comments explain *why*, not *what*. Keep code comments in English.
- Prefer small functions and existing helpers over speculative abstractions.
- Follow the Compose layout: screens/sheets in `ui/`, shared state in `core/`, pure logic in `engine/`, no business logic inside composables.
- Make **atomic Conventional Commits** per logical unit (`feat:`, `fix:`, `test:`, `docs:`, `chore:`).
