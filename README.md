# android-kotlin-template

Reusable **Android Kotlin + Jetpack Compose template repository** distilled from the architecture, UI discipline, CI/CD pipelines, and agent workflow of:

- [`bayurifkialghifari/cameratranslate`](https://github.com/bayurifkialghifari/cameratranslate)
- [`bayurifkialghifari/teddyguard`](https://github.com/bayurifkialghifari/teddyguard)

> **Note for AI coding agents & contributors:** Always read [AGENTS.md](AGENTS.md) first when starting a new project from this template. It flags this repo as a template and includes the complete customization checklist.

## Use This Template

1. Click **Use this template → Create a new repository** on GitHub (or clone and re-initialize git).
2. Ask your coding agent to read `AGENTS.md` and adapt the template for your target app (or follow the checklist in [AGENTS.md](AGENTS.md) manually).
3. Rewrite `AGENTS.md`, `PRD.md`, `DESIGN.md`, `CHANGELOG.md`, and `README.md` for your real project.

## Tech Stack

- **Kotlin** `2.2.21` + **AGP** `8.13.2` + **Gradle** `8.14.3`
- **Jetpack Compose** BOM `2025.10.01` (Material 3, Material Icons Extended, Edge-to-Edge)
- **SDK:** `minSdk 26`, `targetSdk 36`, `compileSdk 36`, JVM target `17`
- **Coroutines:** `kotlinx-coroutines-android:1.9.0`
- **Testing:** `junit:4.13.2` (pure-Kotlin JVM tests in `engine/`)
- **Localization:** English (`values/`) and Indonesian (`values-in/`)
- **Theme:** Light & Dark matte neutral palette with a single swappable accent token
- **CI/CD:** GitHub Actions for unit tests, lint, debug APK, and tag-based signed releases

## Build & Test

Create `local.properties` with your Android SDK path:

```properties
sdk.dir=C\:\\Users\\you\\AppData\\Local\\Android\\Sdk
```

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

## Documentation

- [AGENTS.md](AGENTS.md) — **Read first:** template notice, adaptation checklist, and engineering rules
- [PRD.md](PRD.md) — Fill-in-the-blank PRD template
- [DESIGN.md](DESIGN.md) — Fill-in-the-blank design template (architecture, data flow, persistence, visual identity)
- [CHANGELOG.md](CHANGELOG.md) — Keep a Changelog / SemVer starter
- [docs/building.md](docs/building.md) — Builds, MIUI/HyperOS install notes, signing, and CI release secrets

## License

MIT — see [LICENSE](LICENSE). Projects created from this template may switch to whichever license fits them.
