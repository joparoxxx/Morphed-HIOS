package dev.joparoxxx.hiosenhancer.patches

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.patch

private object DarkThemeLiquidSupportFingerprint : Fingerprint(
    definingClass = "Lcom/transsion/launcher3/setting/DarkThemeSettingActivity;",
    name = "isSupportLiquidEffectEnable",
    returnType = "Ljava/lang/Boolean;",
)

private object SearchBarLiquidSupportFingerprint : Fingerprint(
    definingClass = "Lcom/transsion/launcher3/setting/SearchBarSettingActivity;",
    name = "isSupportLiquidEffectEnable",
    returnType = "Ljava/lang/Boolean;",
)

private object MainSettingsLiquidSupportFingerprint : Fingerprint(
    definingClass = "Lcom/transsion/launcher3/setting/TrSettingActivity;",
    name = "isSupportLiquidEffectEnable",
    returnType = "Ljava/lang/Boolean;",
)

/**
 * Enables HiOS's existing Liquid UI capability checks in the three settings
 * activities confirmed in the 16.3.0.389 decompilation.
 *
 * This does not add blur or fabricate a new renderer. It only makes these
 * activities take their existing Liquid UI code paths.
 */
@Suppress("unused")
val enableExistingLiquidSettingsUi = patch(
    name = "Enable existing Liquid settings UI",
    description = "Enables the launcher's built-in Liquid UI paths in Dark Theme, Search Bar, and main Settings screens.",
    default = false,
) {
    compatibleWith(LauncherCompatibility.HIOS_LAUNCHER_16_3_0_389)

    execute {
        listOf(
            DarkThemeLiquidSupportFingerprint,
            SearchBarLiquidSupportFingerprint,
            MainSettingsLiquidSupportFingerprint,
        ).forEach { fingerprint ->
            fingerprint.method.addInstructions(
                0,
                """
                    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;
                    return-object v0
                """,
            )
        }
    }
}
