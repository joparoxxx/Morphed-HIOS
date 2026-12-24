# Patch roadmap

> Read `BASELINE_AUDIT.md` and this roadmap before continuing. These files are the project source of truth and handoff record.

## Foundation
- [x] Confirm repository access and default branch
- [x] Create isolated `dev` branch; leave `main` untouched
- [x] Add Morphe Gradle project scaffold
- [x] Run CI and verify successful `buildAndroid` step
- [x] Verify CI uploads the generated `.mpp` artifact
- [x] Upload original baseline APK as GitHub Release asset (tag `baseline-hios-16.3.0.389`)
- [x] Verify uploaded APK size and SHA-256 against the Termux source file
- [x] Receive and extract the source handoff archive (26 files; five primary settings classes and resource table)

## Reverse engineering
- [x] Reconfirm package/version/SDK and DEX/resource sizes using AAPT and unzip in Termux
- [x] Decompile all three DEX files with JADX; 11,208 Java files emitted
- [x] Locate the five known settings classes in the decompiled source tree
- [x] Identify primary Quickstep launcher activity and key declared services from manifest
- [x] Inspect the Liquid capability-check implementation and Dark Theme settings flow
- [ ] Inspect exact bytecode/register layout for all candidate methods
- [ ] Inspect Search Bar and main Settings Liquid UI flows in full
- [ ] Identify exact resource IDs and layout/style definitions
- [ ] Validate candidate fingerprints against the exact APK

## Patch modules
- [x] Add opt-in standalone clone patch source: rename manifest package to `dev.joparoxxx.hiosenhancer.launcher`
- [x] Rewrite app-owned provider authorities and declared permission identifiers for clone isolation
- [x] Remove a declared shared system UID from the clone manifest so it does not request an unavailable platform signature identity
- [ ] Build and inspect standalone clone patch against the exact baseline APK
- [ ] Verify output manifest package, provider authority uniqueness, and APK signing/installability
- [ ] Device-test HOME role, app launch, widgets, gestures, recents, and fallback to stock launcher
- [x] Implement first opt-in patch source: existing Liquid UI capability checks for Dark Theme, Search Bar and main Settings
- [x] Compile first Morphe `.mpp` bundle successfully (CI run 51472913152; artifact ID 17722520620)
- [ ] Apply patch to a copy of the baseline APK and confirm all three fingerprints match
- [ ] Verify the patched APK output and run static APK checks
- [ ] Device-test the Liquid settings screens and rollback behavior
- [ ] Appearance: blur/transparency/glass-like styling beyond existing built-in Liquid UI
- [ ] Layout: grid, icon size, dock spacing and labels
- [ ] Icons: shape/style and themed icon controls
- [ ] Motion: workspace, folder and app-drawer animations
- [ ] Add additional independent toggles and strict compatibility guards

## Validation and release
- [x] Build `.mpp` with at least one real HiOS patch source
- [ ] Apply to a copy of the baseline APK
- [ ] Verify APK output, signing and install behavior
- [ ] Test launcher startup, home screen, widgets, gestures, folders and persistence
- [ ] Verify rollback to stock launcher
- [ ] Publish a dev prerelease only after validation

## Rules
- No guessed fingerprints, methods, IDs or package metadata.
- A successful compile is not proof that a patch applies to the target APK.
- No claims of functional support before a successful apply/build test.
- Keep each patch isolated so one failure does not disable unrelated modules.
- Never overwrite or redistribute the user's original APK.

## Current handoff

Standalone clone target package: `dev.joparoxxx.hiosenhancer.launcher` (opt-in patch; not yet built/applied/device-tested).

Original APK release:
https://github.com/joparoxxx/Morphed-HIOS/releases/tag/baseline-hios-16.3.0.389

Source file SHA-256 (verified in Termux):
`890cc81ff9f4f5f01713d82c0bca69499d6df68e3be52100cc04c1f0d9bc756a`

Size: 31,767,547 bytes.

Termux inspection:
- Package: `com.transsion.launcher3`
- Version: `16.3.0.389`; version code: `160300389`
- compileSdk 36, targetSdk 36, minSdk 35
- DEX sizes: 8,294,760 / 7,888,044 / 1,744,388 bytes
- `resources.arsc`: 8,293,728 bytes; binary manifest: 85,460 bytes
- JADX 1.5.5 emitted 11,208 Java files and reported six decompilation errors.

Confirmed decompiled classes:
- `com.transsion.launcher3.setting.TrSettingActivity`
- `com.transsion.launcher3.setting.DarkThemeSettingActivity`
- `com.transsion.launcher3.setting.FolderSettingActivity`
- `com.transsion.launcher3.setting.SearchBarSettingActivity`
- `com.transsion.xlauncher.iconstyle.IconStyleSettingActivity`

First patch source:
`patches/src/main/kotlin/dev/joparoxxx/hiosenhancer/patches/EnableExistingLiquidSettingsUi.kt`

It overrides `isSupportLiquidEffectEnable()` in the three confirmed activity classes to return `Boolean.TRUE`. This selects their existing Liquid UI code paths; it does not add a new blur engine. The Morphe bundle compiles, but the method fingerprints still need to be validated by applying the patch to the exact baseline APK. The patch is opt-in and restricted to version `16.3.0.389`.

Standalone clone patch source: `patches/src/main/kotlin/dev/joparoxxx/hiosenhancer/patches/CloneLauncherAsStandalone.kt`. It changes the manifest identity and app-owned provider/permission identifiers. It deliberately does not claim to reproduce system privileges; Quickstep, gestures, widgets, recents, and HOME-role behavior remain unverified.

Next blocking item: execute the bundle against a copy of the baseline APK and confirm that all three method fingerprints resolve before recommending installation.
