# HiOS Launcher Enhancer — Morphe patches

Experimental, device-specific Morphe patches for the Transsion HiOS Launcher.

**Current target:** HiOS Launcher 16.3.0.389  
**Original package:** `com.transsion.launcher3`  
**Standalone clone package:** `dev.joparoxxx.hiosenhancer.launcher`  
**Device baseline:** TECNO POVA 7 Ultra 5G (LJ9)

> Status: first experimental Liquid Settings UI patch is implemented and its Morphe bundle compiles. The patch has not yet been applied to the baseline APK or tested on-device. Treat it as experimental; do not install a patched launcher without a verified rollback path.

## Current patch

- **Clone launcher as standalone app** — changes the manifest package ID and app-owned provider authorities / permission identifiers so the modified copy can coexist with the stock system launcher. It removes a declared shared system UID because a third-party signature cannot claim that UID.
- **Enable existing Liquid settings UI** — overrides the existing Liquid capability-check methods in Dark Theme, Search Bar, and main Settings activities so those screens take their built-in Liquid UI paths.
- This does not create a new blur renderer or guarantee that every Liquid visual effect is supported by the device.
- Both patches target the original input APK package `com.transsion.launcher3`, version `16.3.0.389`. The clone patch changes the output package to `dev.joparoxxx.hiosenhancer.launcher`.
- Patch is opt-in (not selected by default).

## Development status

The repository is built from the Morphe patches Gradle plugin. The APK baseline and confirmed findings are tracked in [BASELINE_AUDIT.md](BASELINE_AUDIT.md). The actionable work list is [PATCH_ROADMAP.md](PATCH_ROADMAP.md).

## Planned patch modules

- Appearance: transparency, blur and glass-like surfaces where the launcher supports them.
- Layout: workspace grid, icon sizing, dock spacing and labels.
- Icons: icon shape/style and themed-icon behavior.
- Motion: workspace, folder and app-drawer transitions.
- Settings: expose existing hidden options only when the underlying implementation is verified.

Every module will be independently selectable and guarded by exact package/version/fingerprint checks.

## Standalone clone limitations

The cloned APK is a separate ordinary app, not a privileged replacement for the system launcher. HiOS will continue updating its stock launcher independently. A renamed package will not automatically receive privileged permissions, the system Quickstep role, or Transsion-only integrations. Default Home selection, gestures, recents, widgets, and boot behavior must be tested; some may not work outside the preinstalled system package. Keep the stock launcher enabled until the clone passes device testing.

## Build

```bash
./gradlew :patches:buildAndroid
```

The generated bundle is expected under `patches/build/libs/`.

## Safety

Always patch a copy of the untouched APK. A patched launcher is re-signed and may not install as an update over the system-signed launcher. Keep the stock launcher and a tested rollback path. Never install an experimental launcher patch without a recovery route.

## License

GPL-3.0-only. See [LICENSE](LICENSE).
