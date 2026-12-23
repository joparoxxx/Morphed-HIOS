package dev.joparoxxx.hiosenhancer.patches

import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility as MorpheCompatibility

/**
 * Pinned compatibility for the exact APK supplied for this project.
 * Do not broaden this target until another launcher version is analyzed and tested.
 */
object LauncherCompatibility {
    val HIOS_LAUNCHER_16_3_0_389 = MorpheCompatibility(
        name = "HiOS Launcher",
        packageName = "com.transsion.launcher3",
        apkFileType = ApkFileType.APK,
        appIconColor = 0x263238,
        targets = listOf(AppTarget(version = "16.3.0.389"))
    )
}
