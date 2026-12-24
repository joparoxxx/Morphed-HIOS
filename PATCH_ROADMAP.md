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
- [ ] Retrieve the released APK into the analysis environment
- [ ] Decode binary AndroidManifest.xml and resources.arsc
- [ ] Decompile classes.dex, classes2.dex and classes3.dex
- [ ] Map settings, workspace, dock, folder, icon and animation classes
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

The next blocking action is to download the release asset into a readable analysis environment and perform binary/DEX/resource inspection. No behavior-changing patch has been implemented yet.
