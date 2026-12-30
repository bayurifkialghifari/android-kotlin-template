# PRD — AppTemplate

> **TEMPLATE PRD — REPLACE FOR YOUR PROJECT!**  
> This document is a **starter template** derived from [`cameratranslate`](https://github.com/bayurifkialghifari/cameratranslate) and [`teddyguard`](https://github.com/bayurifkialghifari/teddyguard).  
> When starting a new app from this template, read [AGENTS.md](AGENTS.md) first, replace every placeholder section below with your actual product requirements, and remove this template notice.

**Package:** `com.karuhundeveloper.template` *(replace with `com.karuhundeveloper.<slug>`)*  
**Owner:** `bayurifkialghifari` (karuhundeveloper)  
**Platform:** Android (minSdk 26, targetSdk 36, compileSdk 36)  
**Status:** Template v0.1.0  
**Last updated:** 2026-12-30

---

## 1. Problem & Opportunity

*(Describe the real problem your users hit and why existing solutions fall short.)*

## 2. Product Vision & Hook

> **"(One clear sentence describing what the user does and the honest payoff.)"**

*(Short summary of the app's philosophy: local-first, honest UX, minimal footprint.)*

## 3. Target Users

1. **Primary user:** *(Who needs this most and in what situation?)*
2. **Secondary user:** *(Another concrete persona.)*

## 4. Goals

1. *(Concrete, measurable goal #1)*
2. *(Concrete, measurable goal #2)*
3. *(Concrete, measurable goal #3)*

## 5. Explicit Non-Goals (MVP)

- *(What you are intentionally NOT building in v0.1.0)*
- *(No cloud backend, accounts, analytics, or telemetry unless explicitly decided)*

## 6. Core Architecture

- **Pure-Kotlin Engine (`engine/`):** Zero Android imports; 100% JVM unit-testable.
- **State & Persistence (`core/`):** `AppState` (`StateFlow` single source of truth), `Prefs` (`SharedPreferences` for settings only), `ActivityLog` (memory-only ring buffer).
- **UI (`ui/`):** Jetpack Compose Material 3 with matte neutral base + single brand accent color, Light & Dark themes, English & Indonesian strings.
- *(Add app-specific layers, services, or interfaces here.)*

## 7. Features (MVP Scope)

| Feature | Description | Offline / Local Status |
| --- | --- | --- |
| *(Feature 1)* | *(What it does)* | *(e.g. 100% offline)* |
| *(Feature 2)* | *(What it does)* | *(e.g. Optional user-triggered network)* |
| **Session Log** | Memory-only ring buffer for recent events — never persisted to disk. | **100% local / ephemeral** |

## 8. Privacy & Permissions

| Permission | Reason |
| --- | --- |
| *(None by default in template)* | *(Add only permissions the app strictly requires, e.g., `CAMERA`, `INTERNET`, `POST_NOTIFICATIONS`, etc.)* |

## 9. Non-Functional Requirements

- **Startup & responsiveness:** Heavy work runs off the main thread; UI renders immediately.
- **Privacy:** Zero analytics, telemetry, accounts, or remote logging unless explicitly approved.
- **Localization & Theme:** All user-facing strings in both `values/` (EN) and `values-in/` (ID); Light and Dark themes follow system settings.
- **Honesty:** No fabricated statistics, timers, or placeholder claims.

## 10. Success Criteria & Manual Verification

1. `./gradlew testDebugUnitTest lintDebug assembleDebug` passes cleanly.
2. Launches cleanly on a physical Android device (API 26+) in both Light and Dark themes.
3. Core user flows work end-to-end with real state and honest error handling.
4. English and Indonesian strings display properly when switching system language.
5. Limitations and privacy behavior are documented accurately in `README.md`.

## 11. Risks & Mitigations

| Risk | Mitigation |
| --- | --- |
| *(Key technical or UX risk)* | *(How the design handles it honestly)* |

## 12. Release Plan

- `0.1.0` — *(Initial MVP scope)*
- Later — *(Deferred ideas if demand exists)*
