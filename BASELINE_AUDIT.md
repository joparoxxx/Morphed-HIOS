# HiOS Launcher Enhancer — baseline audit

## Source APK
- File: `HiOS.Launcher_16.3.0.389.apk`
- Size: 31,767,547 bytes
- SHA-256: `890cc81ff9f4f5f01713d82c0bca69499d6df68e3be52100cc04c1f0d9bc756a`
- Package: `com.transsion.launcher3`
- Version: `16.3.0.389`; version code: `160300389`
- compileSdk: 36; targetSdk: 36; minSdk: 35
- DEX sizes: `classes.dex` 8,294,760 bytes; `classes2.dex` 7,888,044 bytes; `classes3.dex` 1,744,388 bytes
- `resources.arsc`: 8,293,728 bytes
- `AndroidManifest.xml`: 85,460 bytes

## Source integrity
The original APK was uploaded as a GitHub Release asset:
https://github.com/joparoxxx/Morphed-HIOS/releases/tag/baseline-hios-16.3.0.389

The user downloaded the release asset in Termux and verified that its SHA-256 exactly matches the source APK on the phone:
`890cc81ff9f4f5f01713d82c0bca69499d6df68e3be52100cc04c1f0d9bc756a`

## Termux reverse-engineering evidence
Tools installed: JADX 1.5.5, OpenJDK 21, AAPT/AAPT2.

AAPT reconfirmed package, version, version code, SDK levels, and manifest data. ZIP inspection reconfirmed all three DEX sizes and the resource/manifest sizes above.

JADX command used:
```sh
jadx -r -j 2 --no-inline-anonymous -d jadx-out HiOS.Launcher_16.3.0.389.apk
```
Result: 11,208 Java source files emitted. JADX reported six decompilation errors, so individual class output must be checked before relying on any reconstructed method body.

### Confirmed class paths
- `com.transsion.launcher3.setting.TrSettingActivity`
- `com.transsion.launcher3.setting.DarkThemeSettingActivity`
- `com.transsion.launcher3.setting.FolderSettingActivity`
- `com.transsion.launcher3.setting.SearchBarSettingActivity`
- `com.transsion.xlauncher.iconstyle.IconStyleSettingActivity`

### Preliminary method and field evidence
From the user's grep output:
- `DarkThemeSettingActivity`: `isSupportLiquidEffectEnable()`, `updateSwitch(OSListItemView, boolean)`, `initView(Bundle)`, `doBusiness()`.
- `SearchBarSettingActivity`: `isSupportLiquidEffectEnable()`, `applySearchBarCustomizeVisibility(boolean)`, `updateSwitch(OSListItemView, boolean)`, `initView(Bundle)`, `doBusiness()`.
- `FolderSettingActivity`: `initView(Bundle)`, `doBusiness()`, folder radio-group callbacks, and `updateSwitch(OSListItemView, boolean)`.
- `TrSettingActivity` contains fields associated with grid layout, icon style, folder scroll, search bar, page-turn effect, dock/recents, dynamic-effect customization, and other launcher settings.

These are discovery leads, not validated patch points. Do not infer method semantics solely from names.

### Confirmed manifest components
- Main HOME activity: `com.android.launcher3.uioverrides.QuickstepLauncher`
- Quickstep service: `com.android.quickstep.TouchInteractionService`
- Taskbar service: `com.android.launcher3.taskbar.process.TaskbarInteractionService`
- Notification listener: `com.transsion.xlauncher.popup.NotificationListener`
- Pre-build service: `com.transsion.launcher3.TrLauncherPreBuildService`

## Repository and build evidence
- Repository: `joparoxxx/Morphed-HIOS`
- Active development branch: `dev`; `main` remains untouched.
- Morphe Gradle plugin: `software.morphe.patches` version `2.3.1`.
- CI run `51467497443` completed successfully on commit `f8165dd001dcb331f99a13317836535beaf47048`.
- Artifact: `hios-launcher-enhancer-mpp`, artifact ID `17718398096`, size 12,694 bytes.
- The successful CI run proves only that the scaffold compiles and emits an MPP. It does not prove a functional HiOS patch exists.

## Current limitations
The JADX output currently resides in the user's Termux filesystem. This assistant session cannot directly read that local directory. No exact method body, DEX offset, instruction sequence, resource ID, or fingerprint has yet been independently inspected here. Avoid asking the user to manually inspect Java source; if further device-side transfer is needed, request one compact archive of the targeted files rather than repeated command output.

## Patch status
- No behavior-changing patch implemented.
- No patched APK generated.
- No install or device validation performed.
- Original APK must remain untouched.
- All development remains on `dev`; never merge to `main` without explicit user approval.

## Next work
1. Obtain the five targeted Java source files and relevant resource table in one compact archive, or retrieve the original APK into a capable analysis environment.
2. Inspect method bodies and map DEX/resource fingerprints.
3. Implement one minimal, strictly version-gated patch first; build and apply to a copy.
4. Expand into independent appearance, layout, icon, folder and animation modules only after the first patch applies cleanly.
5. Keep roadmap status evidence-based; never call a scaffold or untested patch functional.
