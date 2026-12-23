# Patch roadmap

> Read `BASELINE_AUDIT.md` and this roadmap before continuing. These files are the project source of truth and handoff record.

## Foundation
- [x] Confirm repository access and default branch
- [x] Create isolated `dev` branch; leave `main` untouched
- [x] Record APK identity, SHA-256, archive structure and known identifiers
- [ ] Complete official Morphe Gradle project scaffold
- [ ] Add CI build and verify a clean `.mpp` build

## Reverse engineering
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
- [ ] Build .mpp using the official Morphe Gradle task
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
