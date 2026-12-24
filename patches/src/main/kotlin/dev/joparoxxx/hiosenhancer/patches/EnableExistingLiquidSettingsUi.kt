package dev.joparoxxx.hiosenhancer.patches

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.patch

// DarkThemeSettingActivity returns java.lang.Boolean (boxed).
private object DarkThemeLiquidSupportFingerprint : Fingerprint(
    definingClass = "Lcom/transsion/launcher3/setting/DarkThemeSettingActivity;",
    name = "isSupportLiquidEffectEnable",
    returnType = "Ljava/lang/Boolean;",
)

// SearchBarSettingActivity and TrSettingActivity return primitive boolean (Z).
private object SearchBarLiquidSupportFingerprint : Fingerprint(
    definingClass = "Lcom/transsion/launcher3/setting/SearchBarSettingActivity;",
    name = "isSupportLiquidEffectEnable",
    returnType = "Z",
)

private object MainSettingsLiquidSupportFingerprint : Fingerprint(
    definingClass = "Lcom/transsion/launcher3/setting/TrSettingActivity;",
    name = "isSupportLiquidEffectEnable",
    returnType = "Z",
)

/**
 * Enables the launcher's existing Liquid UI capability paths in the three
 * settings activities. It does not add a blur renderer or new visual assets.
 *
 * Each method uses its actual DEX return type: Boolean for Dark Theme,
 * primitive boolean for Search Bar and main Settings.
 */
@Suppress("unused")
val enableExistingLiquidSettingsUi = patch(
    name = "Enable existing Liquid settings UI",
    description = "Enables the launcher's built-in Liquid UI paths in Dark Theme, Search Bar, and main Settings screens.",
    default = false,
) {
    compatibleWith(LauncherCompatibility.HIOS_LAUNCHER_16_3_0_389)

    execute {
        DarkThemeLiquidSupportFingerprint.method.addInstructions(
            0,
            """
                sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;
                return-object v0
            """,
        )

        SearchBarLiquidSupportFingerprint.method.addInstructions(
            0,
            """
                const/4 v0, 0x1
                return v0
            """,
        )

        MainSettingsLiquidSupportFingerprint.method.addInstructions(
            0,
            """
                const/4 v0, 0x1
                return v0
            """,
        )
    }
}
