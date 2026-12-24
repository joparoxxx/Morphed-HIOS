# Patch roadmap

> Read `BASELINE_AUDIT.md` and this roadmap before continuing. These files are the project source of truth and handoff record.

## Foundation
- [x] Confirm repository access and default branch
- [x] Create isolated `dev` branch; leave `main` untouched
- [x] Add Morphe Gradle project scaffold
- [x] Run CI and verify successful `buildAndroid` step
- [x] Verify CI uploads the generated `.mpp` artifact (run 51467497443; artifact ID 17718398096)
- [x] Upload original baseline APK as GitHub Release asset (tag `baseline-hios-16.3.0.389`)
- [x] Verify uploaded APK size and SHA-256 against the Termux source file

## Reverse engineering
- [x] Reconfirm package/version/SDK and DEX/resource sizes using AAPT and unzip in Termux
- [x] Decompile all three DEX files with JADX; 11,208 Java files emitted
- [x] Locate the five known settings classes in the decompiled source tree
- [x] Identify primary Quickstep launcher activity and key declared services from manifest
- [ ] Retrieve decompiled source bundle into the repository analysis workspace
- [ ] Inspect exact method bodies and bytecode for settings, workspace, dock, folder, icon and animation classes
- [ ] Identify exact resource IDs and layout/style definitions
- [ ] Validate candidate fingerprints against the exact APK

## Patch modules
- [ ] Appearance: blur/transparency/glass-like styling
- [ ] Layout: grid, icon size, dock spacing and labels
- [ ] Icons: shape/style and themed icon controls
- [ ] Motion: workspace, folder and app-drawer animations
- [ ] Settings: expose verified existing options
- [ ] Add independent toggles and strict compatibility guards

## Validation and release
- [ ] Build `.mpp` with at least one real HiOS patch
- [ ] Apply to a copy of the baseline APK
- [ ] Verify APK output, signing and install behavior
- [ ] Test launcher startup, home screen, widgets, gestures, folders and persistence
- [ ] Verify rollback to stock launcher
- [ ] Publish a dev prerelease only after validation

## Rules
- No guessed fingerprints, methods, IDs or package metadata.
- No claims of functional support before a successful apply/build test.
- Keep each patch isolated so one failure does not disable unrelated modules.
- Never overwrite or redistribute the user's original APK.
- A successful empty/scaffold build is not a functional launcher patch.

## Current handoff
The original APK is available at the GitHub Release URL:
https://github.com/joparoxxx/Morphed-HIOS/releases/tag/baseline-hios-16.3.0.389

Source file SHA-256 (verified in Termux):
`890cc81ff9f4f5f01713d82c0bca69499d6df68e3be52100cc04c1f0d9bc756a`
Size: 31,767,547 bytes.

Termux inspection reconfirmed:
- Package: `com.transsion.launcher3`
- Version: `16.3.0.389`; version code: `160300389`
- compileSdk 36, targetSdk 36, minSdk 35
- DEX sizes: 8,294,760 / 7,888,044 / 1,744,388 bytes
- `resources.arsc`: 8,293,728 bytes; binary manifest: 85,460 bytes
- JADX 1.5.5 emitted 11,208 Java files. It reported six decompilation errors; the bulk output exists and the five settings classes below were found.

Confirmed decompiled class paths:
- `com.transsion.launcher3.setting.TrSettingActivity`
- `com.transsion.launcher3.setting.DarkThemeSettingActivity`
- `com.transsion.launcher3.setting.FolderSettingActivity`
- `com.transsion.launcher3.setting.SearchBarSettingActivity`
- `com.transsion.xlauncher.iconstyle.IconStyleSettingActivity`

Confirmed manifest components include:
- Home activity: `com.android.launcher3.uioverrides.QuickstepLauncher`
- Quickstep service: `com.android.quickstep.TouchInteractionService`
- Taskbar service: `com.android.launcher3.taskbar.process.TaskbarInteractionService`
- Transsion notification listener: `com.transsion.xlauncher.popup.NotificationListener`
- Transsion pre-build service: `com.transsion.launcher3.TrLauncherPreBuildService`

Preliminary method evidence from JADX output:
- `DarkThemeSettingActivity`: `isSupportLiquidEffectEnable()`, `updateSwitch(...)`, `initView(Bundle)`, `doBusiness()`
- `SearchBarSettingActivity`: `isSupportLiquidEffectEnable()`, `applySearchBarCustomizeVisibility(boolean)`, `updateSwitch(...)`, `initView(Bundle)`, `doBusiness()`
- `FolderSettingActivity`: `initView(Bundle)`, `doBusiness()`, folder radio-group callbacks and `updateSwitch(...)`
- `TrSettingActivity`: fields for grid, icon style, folder, search bar, page effect, dock/recents, dynamic effect customization and related settings.
These names are leads only. Method bodies, DEX offsets, instructions, resource IDs and safe patch points remain unverified.

Next blocking item: make the JADX output available to the analysis workspace without asking the user to manually inspect source. A compact archive containing the five settings Java files plus relevant resource tables is sufficient for the first targeted pass; obtain it only if direct APK analysis is unavailable.
