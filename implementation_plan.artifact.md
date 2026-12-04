# Plan: Convert AOSP Launcher3 to a Gradle-based Android Studio project

## Goal
Make this AOSP Launcher3 (android15-release) source tree buildable and runnable from Android
Studio on Windows, producing a normal installable debug APK (`com.android.launcher3`) that can
run on an emulator/device as the Home app.

## Strategy
Build the **base Launcher3 variant** (`src` + `src_no_quickstep` + `src_build_config`) — the
same sources the AOSP `Launcher3` target uses. Exclude `quickstep/`, `go/`, and `tests/`
(platform-only variants). Replace AOSP-Soong build inputs with Gradle equivalents, vendoring
the few platform libraries from AOSP source.

## Key substitutions (Soong → Gradle)
| AOSP dependency | Gradle replacement |
|---|---|
| `iconloader_base` (`com.android.launcher3.icons.*`: BaseIconFactory, FastBitmapDrawable, DotRenderer, …) | Vendor sources from AOSP `frameworks/libs/systemui` (iconloaderlib) |
| `animationlib` (`com.android.app.animation.Interpolators`) | Vendor from same AOSP repo |
| `com_android_launcher3_flags_lib`, `com_android_wm_shell_flags_lib`, `com.android.window.flags` | Generate `Flags.java` (default `true`) from `aconfig/*.aconfig` + placeholders for wm.shell/window flags |
| `SystemUI-statsd` (`com.android.systemui.shared.system.SysUiStatsLog`) | Stub with the constants used (stats logging becomes a no-op) |
| `launcher-testing-shared` (if referenced) | Stub the handful of classes used |
| androidx libs (recyclerview, preference, slice-view, window, material, coroutines…) | Maven artifacts |
| protobuf `launcher_log_protos_lite` | `protobuf-javalite` Gradle plugin + `protos/` srcset |
| `${applicationId}` manifest placeholders | Merged manifest for Gradle (`src/main/AndroidManifest.xml`) with real IDs |

## Steps
1. **Vendor platform libs** — shallow-clone `platform_frameworks_libs_systemui` (AOSP mirror),
   copy `iconloaderlib` + `animationlib` Java sources into `Launcher3/src_icons/` (same package
   names, no conflicts with existing files). Falls back to fetching from GitHub mirror if
   android.googlesource.com is blocked.
2. **Generate flag classes** — parse `aconfig/*.aconfig` → `src_flags/com/android/launcher3/Flags.java`
   (all flags default `true`); placeholders for `com.android.wm.shell.flags.Flags` and
   `com.android.window.flags.Flags` (only the methods referenced).
3. **Create stubs** — `src_stubs/com/android/systemui/shared/system/SysUiStatsLog.java` (constants
   only) and any other platform-only classes discovered at compile time.
4. **Gradle wiring** —
   - `settings.gradle.kts` (repo root), `gradle.properties`, `local.properties` (SDK path).
   - `Launcher3/build.gradle.kts`: namespace `com.android.launcher3`, applicationId
     `com.android.launcher3`, compileSdk 35, minSdk 30, Kotlin + protobuf-javalite plugins,
     sourceSets → `src`, `src_no_quickstep`, `src_build_config`, `src_flags`, `src_stubs`,
     `src_plugins`, vendored dirs, `res/`, custom manifest.
   - Merged `src/main/AndroidManifest.xml` (main + common, placeholders resolved,
     system-only permissions like `ROTATE_SURFACE_FLINGER` dropped, privileged attrs removed).
   - Manifest `<queries>`/`QUERY_ALL_PACKAGES` kept so app discovery works outside system.
5. **Gradle toolchain** — download Gradle 8.10+ distribution, run `gradle wrapper` to generate
   the wrapper (IDE-sync friendly).
6. **Build & fix loop** — `gradlew :Launcher3:assembleDebug`, resolve compile/AAPT errors
   iteratively (expected: hidden-API usage, stray internal imports, resource issues).
7. **Run** — produce `debug.apk`, then install on an emulator/device when available
   (`adb install -r`) and set as Home. Document a device-free verification too.
8. **Housekeeping** — `.gitignore` for `build/`, `.gradle/`, `local.properties`; keep AOSP files
   (`Android.bp`, original manifests) untouched so the tree still works for AOSP builds.

## Out of scope
- Quickstep/Go variants, TAPL tests, device-encrypted privileged app behavior, actual Soong build.
- Pixel-unique features that require platform signature permissions will silently degrade.

## Risks
- Some hidden-API usages may need small source shims (compile-error-driven).
- Icon normalization/theming may look slightly different than the platform build (vendored libs
  mitigate this).
- Requires network for Gradle/AGP/androidx/SDK downloads.
