# HiOS Launcher Enhancer — Morphe patches

Experimental, device-specific Morphe patches for the Transsion HiOS Launcher.

**Current target:** HiOS Launcher 16.3.0.389  
**Package:** `com.transsion.launcher3`  
**Device baseline:** TECNO POVA 7 Ultra 5G (LJ9)

> Status: reverse-engineering in progress. No functional patch or installable patched APK has been released. Do not add this source to Morphe Manager expecting a working patch yet.

## Development status

The repository is being built from the official Morphe Patches template. The APK baseline and all confirmed findings are tracked in [BASELINE_AUDIT.md](BASELINE_AUDIT.md). The actionable work list is [PATCH_ROADMAP.md](PATCH_ROADMAP.md).

## Planned patch modules

- Appearance: transparency, blur and glass-like surfaces where the launcher supports them.
- Layout: workspace grid, icon sizing, dock spacing and labels.
- Icons: icon shape/style and themed-icon behavior.
- Motion: workspace, folder and app-drawer transitions.
- Settings: expose existing hidden options only when the underlying implementation is verified.

Every module will be independently selectable and guarded by exact package/version/fingerprint checks.

## Build

The project follows the Morphe patches Gradle plugin and template. Once the build scaffold is complete, use:

```bash
./gradlew buildAndroid
```

The generated bundle is expected under `patches/build/libs/`.

## Safety

Always patch a copy of the untouched APK. A patched launcher is re-signed and may not install as an update over the system-signed launcher. Keep the stock launcher and a tested rollback path. Never install an experimental launcher patch without a recovery route.

## License

GPL-3.0-only. See [LICENSE](LICENSE).
