# HiOS Launcher Enhancer — baseline audit

## Source APK
- File: `HiOS Launcher_16.3.0.389.apk`
- Size: 31,767,547 bytes
- SHA-256: `890cc81ff9f4f5f01713d82c0bca69499d6df68e3be52100cc04c1f0d9bc756a`
- Package previously identified: `com.transsion.launcher3` (must be reconfirmed by binary inspection in this session)
- Version previously identified: `16.3.0.389`, version code `160300389` (must be reconfirmed by binary inspection)
- Earlier recorded compileSdk: 36 / Android 16
- Earlier recorded ZIP entries: 2,710
- Earlier recorded DEX sizes: classes.dex (8,294,760 bytes), classes2.dex (7,888,044 bytes), classes3.dex (1,744,388 bytes)
- Earlier recorded native libraries: `lib/arm64-v8a/libjni_aiinterface.so`, `lib/arm64-v8a/libmmkv.so`
- Earlier recorded resources.arsc: 8,293,728 bytes
- Earlier recorded AndroidManifest.xml: 85,460 bytes

### Current source verification
The user ran `sha256sum` in Termux against the APK in the phone's Download folder. The result was exactly:
`890cc81ff9f4f5f01713d82c0bca69499d6df68e3be52100cc04c1f0d9bc756a`

The APK was uploaded as a GitHub Release asset:
https://github.com/joparoxxx/Morphed-HIOS/releases/tag/baseline-hios-16.3.0.389

GitHub reported the asset as uploaded with size 31,767,547 bytes. This confirms the uploaded asset metadata and source-file hash reported by Termux; it does not yet mean the binary has been decompiled in the current analysis environment.

## Confirmed identifiers (prior inspection; reconfirm)
Earlier manifest/DEX string inspection reported `com.transsion.launcher3`, `com.android.launcher3`, `TrSettingActivity`, `DarkThemeSettingActivity`, `FolderSettingActivity`, `SearchBarSettingActivity`, and `IconStyleSettingActivity`. These are leads, not validated patch fingerprints.

## Repository and build evidence
- Repository: `joparoxxx/Morphed-HIOS`
- Active branch: `dev`; `main` remains untouched.
- Morphe Gradle plugin: `software.morphe.patches` version `2.3.1`.
- CI run `51467497443` completed successfully on commit `f8165dd001dcb331f99a13317836535beaf47048`.
- Uploaded workflow artifact: `hios-launcher-enhancer-mpp`, artifact ID `17718398096`, size 12,694 bytes, expires 2027-01-06.
- A successful scaffold build proves the Gradle/Morphe project compiles and produces an artifact; it does **not** prove that a HiOS modification patch exists or works.
- No behavior-changing patch is implemented. No patched APK or installable launcher has been produced.

## Limits of current inspection
The existing findings are archive/manifest/string-level baseline information from earlier inspection, not a full current-session decompilation. Exact method fingerprints, resource IDs, view hierarchy, and safe insertion points have not been validated.

## Continuity protocol — source of truth
Before every development session, read this file and `PATCH_ROADMAP.md`. Record exact class/method signatures, resource names and IDs, DEX location and relevant instructions, tool names and versions, commands and output evidence, build/test results, and remaining uncertainty.

Never mark a patch complete until it compiles, matches the target APK, applies successfully, and passes validation.

## Current handoff
- Completed: isolated `dev` branch, Morphe scaffold, successful CI build and artifact upload, original APK Release upload, source-file SHA-256 verification.
- Next exact action: retrieve the release APK into the analysis environment; verify its downloaded hash; decode manifest/resources and decompile all three DEX files.
- Not complete: current-session binary verification, exact fingerprint mapping, resource mapping, behavior-changing patches, patch application, and device validation.
