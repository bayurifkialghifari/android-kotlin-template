# Changelog

> **TEMPLATE CHANGELOG — RESET FOR YOUR PROJECT!**  
> This repository starts as a reusable template (`android-kotlin-template`) based on [`cameratranslate`](https://github.com/bayurifkialghifari/cameratranslate) and [`teddyguard`](https://github.com/bayurifkialghifari/teddyguard).  
> When starting a new app from this template, read [AGENTS.md](AGENTS.md), replace the header and entries below with your own app's history, and remove this template notice.

All notable changes to **AppTemplate** (`com.karuhundeveloper.template`) are documented here.

Format follows [Keep a Changelog](https://keepachangelog.com/en/1.1.0/) and versioning follows [Semantic Versioning](https://semver.org/).

## [Unreleased]

- Replace template scaffold with actual project features and documentation (see `AGENTS.md` checklist).

## [0.1.0] - 2026-12-30

### Added
- Initial **Android Kotlin + Jetpack Compose template** distilled from `cameratranslate` and `teddyguard`.
- Gradle `8.14.3` / AGP `8.13.2` / Kotlin `2.2.21` / Compose BOM `2025.10.01` (`compileSdk 36`, `targetSdk 36`, `minSdk 26`, JVM target `17`).
- Pure-Kotlin zero-Android-dependency `engine/` package (`Models.kt`) with JVM unit tests (`SampleEngineTest.kt`).
- State & privacy-first core layer: `AppState` (`StateFlow`), `Prefs` (`SharedPreferences`), and memory-only `ActivityLog` ring buffer.
- Industrial matte stone / obsidian Compose theme (`Theme.kt`) with Light & Dark modes and a single replaceable accent color token.
- Starter UI screens & components: `HomeScreen`, `LogScreen`, `MenuSheet`, `HelpSheet`, `AppMark`, `ModeSegmentedPill`, and `StatusPill`.
- Full English (`values/strings.xml`) and Indonesian (`values-in/strings.xml`) localization.
- Release signing config via gitignored `keystore.properties` or CI env vars (`APP_KEYSTORE*`), plus version overrides (`-PappVersionName`, `-PappVersionCode`).
- GitHub Actions workflows: `ci.yml` (`testDebugUnitTest`, `lintDebug`, `assembleDebug`) and tag-based `release.yml`.
- Template documentation: `AGENTS.md`, `PRD.md`, `DESIGN.md`, `CHANGELOG.md`, `README.md`, and `docs/building.md` (all marked as templates for first-run adaptation).
