# HiOS Launcher Enhancer — baseline audit

## Source APK
- File: `HiOS Launcher_16.3.0.389.apk`
- Previously recorded size: 31,767,547 bytes
- Previously recorded SHA-256: `890cc81ff9f4f5f01713d82c0bca69499d6df68e3be52100cc04c1f0d9bc756a`
- Previously recorded package: `com.transsion.launcher3`
- Previously recorded version name: `16.3.0.389`
- Previously recorded version code: `160300389`
- Previously recorded compileSdk: 36 / Android 16
- Previously recorded ZIP entries: 2,710
- Previously recorded DEX: classes.dex (8,294,760 bytes), classes2.dex (7,888,044 bytes), classes3.dex (1,744,388 bytes)
- Previously recorded native libraries: `lib/arm64-v8a/libjni_aiinterface.so`, `lib/arm64-v8a/libmmkv.so`
- Previously recorded resources.arsc: 8,293,728 bytes
- Previously recorded AndroidManifest.xml: 85,460 bytes
- **Verification note:** These values were carried forward from the earlier APK inspection report. The original APK is not currently available as a readable attachment in this work session, so its hash and metadata must be re-verified when the APK is re-uploaded. Do not use these values as proof of a newly inspected binary.

## Confirmed identifiers (prior inspection)
Manifest/DEX string inspection previously reported `com.transsion.launcher3`, `com.android.launcher3`, `TrSettingActivity`, `DarkThemeSettingActivity`, `FolderSettingActivity`, `SearchBarSettingActivity`, and `IconStyleSettingActivity`. This suggests a Transsion-customized Launcher3 codebase. Reconfirm against the re-uploaded APK before using these as patch fingerprints.

## Repository and build evidence
- Repository: `joparoxxx/Morphed-HIOS`
- Active branch: `dev`; `main` remains untouched.
- Morphe Gradle plugin: `software.morphe.patches` version `2.3.1`.
- The scaffold CI run `51467138656` completed with conclusion `success` on commit `da6e5e316c63be94b1cfc22a63ef79a80402a461`; its `Build Morphe patch bundle` step succeeded.
- A later workflow update adds upload of `patches/build/libs/*.mpp` as a 14-day Actions artifact. That artifact-upload workflow run must be checked independently.
- A successful scaffold build proves the Gradle/Morphe project compiles; it does **not** prove that a HiOS modification patch exists or works.
- No behavior-changing patch is implemented. No patched APK or installable launcher has been produced.

## Confirmed identifiers / source structure
The repository is configured for package `com.transsion.launcher3`, version `16.3.0.389`. The compatibility declaration is only a version gate; it is not a bytecode fingerprint and does not prove runtime compatibility.

## Limits of current inspection
This is archive/manifest/string-level baseline information from the earlier session, not a full decompilation. Exact method fingerprints, resource IDs, view hierarchy, and safe insertion points have not been validated. The original APK must be re-uploaded to continue reliable reverse engineering.

## Continuity protocol — source of truth
Before every development session, read this file and `PATCH_ROADMAP.md`. Continue from the recorded state; do not repeat completed checks unless the APK hash changes or a result is disproven.

For every new finding, record exact class/method signatures, resource names and IDs, DEX location and relevant instructions, tool names and versions, commands and output evidence, build/test results, and remaining uncertainty.

Update the roadmap when status changes. Never mark a patch complete until it compiles, matches the target APK, applies successfully, and passes validation.

## Current handoff
- Completed: repository scaffold, `dev` branch, baseline report, Morphe Gradle build validation.
- Completed CI evidence: `51467138656` — successful `buildAndroid` step.
- In progress: CI artifact retention workflow; verify that the generated `.mpp` is uploaded successfully.
- Blocker: original `HiOS Launcher_16.3.0.389.apk` is not accessible in the current work session. Re-upload the APK to resume decompilation and fingerprint discovery.
- Next exact action after re-upload: verify SHA-256 and package/version, then decode binary manifest/resources and decompile all three DEX files.
- Not complete: exact fingerprint mapping, resource mapping, behavior-changing patches, patch application, and device validation.
