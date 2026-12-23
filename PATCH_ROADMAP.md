# Patch roadmap

> Read `BASELINE_AUDIT.md` and this roadmap before continuing. These files are the project source of truth and handoff record.

## Foundation
- [x] Confirm repository access and default branch
- [x] Create isolated `dev` branch; leave `main` untouched
- [x] Record initial APK metadata from earlier inspection (re-verify when APK is re-uploaded)
- [x] Add Morphe Gradle project scaffold
- [x] Run CI and verify successful `buildAndroid` step (run 51467138656)
- [ ] Verify CI uploads the generated `.mpp` artifact

## Reverse engineering
- [ ] Re-upload and re-verify exact baseline APK (SHA-256/package/version)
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
- [ ] Build .mpp with at least one real HiOS patch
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
