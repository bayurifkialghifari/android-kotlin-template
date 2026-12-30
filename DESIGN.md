# Design — AppTemplate

> **TEMPLATE DESIGN DOC — UPDATE IMMEDIATELY FOR YOUR PROJECT!**  
> This document is a **starter design template** distilled from [`cameratranslate`](https://github.com/bayurifkialghifari/cameratranslate) and [`teddyguard`](https://github.com/bayurifkialghifari/teddyguard).  
> When starting a new app from this template, read [AGENTS.md](AGENTS.md) first, **replace every placeholder section below** to match the target project's architecture, data flow, persistence, UI/brand identity, and screens, then remove this template notice.

---

## 1. Architecture Overview

*(Summarize the app's high-level design in 2–4 sentences: single-module or multi-module, key entry points like Activity / Service / Tile, and whether there is any backend/network path.)*

```text
app/src/main/java/com/karuhundeveloper/template/   # TODO(template): rename package
├── TemplateApp.kt             Application: restores persisted prefs into AppState
├── MainActivity.kt            Edge-to-edge Compose host (add permission/intent launchers as needed)
├── engine/                    Pure Kotlin (ZERO Android imports, 100% JVM unit-testable)
│   └── Models.kt              *(Replace with domain models, algorithms, parsers, math helpers)*
├── core/
│   ├── AppState.kt            Process-wide StateFlow single source of truth
│   ├── Prefs.kt               SharedPreferences wrapper for lightweight settings
│   └── ActivityLog.kt         Memory-only ring buffer (never persisted to disk)
├── ui/
│   ├── TemplateRoot.kt        Screen routing, safe insets, bottom sheets
│   ├── HomeScreen.kt          Top bar, hero mark, primary actions, mode pill, summary card
│   ├── LogScreen.kt           In-memory session event viewer with Clear action
│   ├── Sheets.kt              Menu and About/Help bottom sheets
│   ├── Components.kt          AppMark, ModeSegmentedPill, StatusPill
│   └── theme/Theme.kt         Matte stone/obsidian neutral base + single accent token
└── util/
    └── Format.kt              Locale-aware number and timestamp formatters
```

*(Add project-specific packages as needed — e.g. `data/`, `camera/`, `vpn/`, `audio/`, `overlay/`, `tile/`, etc. — and list each file's single responsibility.)*

## 2. Core Data Flow

*(Replace with an ASCII flow diagram showing how user input / frames / packets / events move through your pure-Kotlin `engine/`, optional background workers/services, `AppState`, and Compose UI.)*

```text
User Input / Event / Sensor
   │
   ▼
[Platform Layer / Controller]  (runs off the main thread)
   │
   ▼
[engine/ Pure-Kotlin Logic]    (unit-tested on JVM, zero Android imports)
   │
   ▼
AppState (StateFlow) ──▶ Compose UI (Light & Dark, EN & ID)
```

## 3. Lifecycle & Threading

- **Main thread:** Compose rendering and lightweight state reads only.
- **Background work:** *(Specify coroutine dispatchers / executors used for I/O, network, media, camera, or services.)*
- **Resource cleanup:** *(Specify what stops in `onStop()`, explicit stop intent actions, or `Service.onDestroy()`.)*
- **Process death:** *(Document what survives via `SharedPreferences` vs what resets in memory.)*

## 4. Persistence

| Data | Location | Lifetime |
| --- | --- | --- |
| App preferences (mode, toggles) | `SharedPreferences` (`app_template_prefs`) | Until app data clear |
| Activity / session log | Memory (`ActivityLog`) | Until process stops |
| *(Add project data here)* | *(File / Prefs / Room?)* | *(Lifetime)* |

*(State clearly if there is no database and no cloud sync. Update this table before adding Room/SQLite/files.)*

## 5. Visual Identity & Brand

Inherited neutral base from `CameraTranslate` and `TeddyGuard` (zero generic SaaS blue):

- **Light:** matte stone paper `#F4F4F0`, surface `#FFFFFF`, muted `#E7E7E0`, ink `#101114`.
- **Dark:** obsidian carbon `#0B0C0E`, surface `#141619`, muted `#1E2025`, ink `#F4F4F0`.
- **Single Brand Accent:** *(Replace default Acid Volt `#C8F135` / olive `#476400` in `ui/theme/Theme.kt` with your project's single accent color and high-contrast ink pair — e.g., Orange `#ED6A1E` in `TeddyGuard`.)*
- **Icon Mark:** *(Describe the clean minimal silhouette for `AppMark` and `res/drawable/ic_launcher_foreground.xml`.)*
- **Typography:** crisp system sans-serif with tight display tracking (`-0.8sp`), tabular numbers where live metrics appear.
- **Honesty & restraint rules:** no decorative gradients, no fake charts, no invented numbers, no looping decorative animations.

## 6. Screens & Navigation

| Surface | Purpose |
| --- | --- |
| **Home** | *(Describe the primary home layout: top bar, hero, primary actions, summary card.)* |
| **Activity Log** | In-memory session event viewer with Clear action. *(Keep, adapt, or remove.)* |
| **Menu Sheet** | Entry points to log/settings/help/GitHub. |
| **Help / About Sheet** | Plain-language explanation of how it works and honest limitations. |
| *(Add app screens/sheets)* | *(One-line purpose)* |

## 7. Privacy, Security & Limitations

- **Privacy:** *(What stays on-device? Any network calls — when are they triggered, and what data leaves the device?)*
- **Permissions:** *(Justify each Android permission added to `AndroidManifest.xml`.)*
- **Honest limitations:** *(List clearly what the app does NOT support or cannot do.)*

## 8. Testing Strategy

- **Unit tests (`app/src/test/.../engine/`):** *(List pure-Kotlin invariants, parsers, and edge cases covered on the JVM.)*
- **Device verification:** *(Real device checks for Light & Dark themes, EN & ID locales, permissions, and core flows.)*
- **Release checks:** *(Signed APK install-over-previous test, CI green checks.)*

## 9. Future Work

- *(Optional backlog items deferred beyond v0.1.0.)*
