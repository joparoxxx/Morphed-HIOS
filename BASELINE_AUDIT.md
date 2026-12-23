# HiOS Launcher Enhancer — baseline audit

## Source APK
- File: `HiOS Launcher_16.3.0.389.apk`
- Size: 31,767,547 bytes
- SHA-256: `890cc81ff9f4f5f01713d82c0bca69499d6df68e3be52100cc04c1f0d9bc756a`
- Package: `com.transsion.launcher3`
- Version name: `16.3.0.389`
- Version code: `160300389`
- compileSdk: 36 / Android 16
- ZIP entries: 2,710
- DEX: classes.dex (8,294,760 bytes), classes2.dex (7,888,044 bytes), classes3.dex (1,744,388 bytes)
- Native libraries: `lib/arm64-v8a/libjni_aiinterface.so`, `lib/arm64-v8a/libmmkv.so`
- resources.arsc: 8,293,728 bytes
- AndroidManifest.xml: 85,460 bytes

## Confirmed identifiers
Manifest/DEX string inspection found `com.transsion.launcher3`, `com.android.launcher3`, `TrSettingActivity`, `DarkThemeSettingActivity`, `FolderSettingActivity`, `SearchBarSettingActivity`, and `IconStyleSettingActivity`. This indicates a Transsion-customized Launcher3 codebase.

## Limits of current inspection
This is archive, manifest and string-level baseline inspection, not a full decompilation. Exact method fingerprints, resource IDs, view hierarchy, and safe insertion points have not yet been validated. No behavior-changing patch is implemented. The source APK has not been modified.

## Continuity protocol — source of truth
Before every development session, read this file and `PATCH_ROADMAP.md`. Continue from the recorded state; do not repeat completed checks unless the APK hash changes or a result is disproven.

For every new finding, record exact class/method signatures, resource names and IDs, DEX location and relevant instructions, tool names and versions, commands and output evidence, build/test results, and remaining uncertainty.

Update the roadmap when status changes. Never mark a patch complete until it compiles, matches the target APK, applies successfully, and passes validation.

## Current handoff
- Repository initialized on `dev` from `main`.
- Morphe Gradle project scaffold is being added.
- Next: finish Gradle wrapper/CI, validate a clean `.mpp` build, then decompile all three DEX files and decode resources.
- Not complete: exact fingerprint mapping, resource mapping, patch implementations, .mpp build, patch application, device validation.
