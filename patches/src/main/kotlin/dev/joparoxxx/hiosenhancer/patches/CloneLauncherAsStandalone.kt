package dev.joparoxxx.hiosenhancer.patches

import app.morphe.patcher.patch.document
import app.morphe.patcher.patch.patch

/**
 * Creates an independently installable copy of the launcher.
 *
 * The patch changes only the manifest identity and app-owned manifest authorities /
 * permission identifiers. Component class names remain unchanged because they are
 * Java/Kotlin implementation names, not the installed application ID.
 *
 * This does not grant privileged/system permissions or make Quickstep integration
 * available to a non-system package.
 */
@Suppress("unused")
val cloneLauncherAsStandalone = patch(
    name = "Clone launcher as standalone app",
    description = "Changes the installed package ID so the modified launcher can be installed beside the stock system launcher.",
    default = false,
) {
    compatibleWith(LauncherCompatibility.HIOS_LAUNCHER_16_3_0_389)

    execute {
        val originalPackage = "com.transsion.launcher3"
        val clonedPackage = "dev.joparoxxx.hiosenhancer.launcher"

        document("AndroidManifest.xml").use { manifest ->
            val root = manifest.documentElement

            val currentPackage = root.getAttribute("package")
            if (currentPackage != originalPackage) {
                throw IllegalStateException(
                    "Unexpected launcher package in manifest: $currentPackage"
                )
            }

            root.setAttribute("package", clonedPackage)

            // A clone cannot claim the system launcher shared UID. Keeping it would
            // make installation fail because this APK is not signed by the platform key.
            if (root.hasAttribute("android:sharedUserId")) {
                root.removeAttribute("android:sharedUserId")
            }

            // Rewrite provider authorities to avoid colliding with the stock launcher.
            val providers = root.getElementsByTagName("provider")
            for (index in 0 until providers.length) {
                val provider = providers.item(index) as? org.w3c.dom.Element ?: continue
                if (!provider.hasAttribute("android:authorities")) continue

                val authorities = provider.getAttribute("android:authorities")
                provider.setAttribute(
                    "android:authorities",
                    authorities.split(';').joinToString(";") { authority ->
                        when {
                            authority == originalPackage -> clonedPackage
                            authority.startsWith("$originalPackage.") ->
                                clonedPackage + authority.removePrefix(originalPackage)
                            else -> authority
                        }
                    },
                )
            }

            // Keep app-defined permission identifiers internally consistent.
            val permissionTags = listOf("permission", "permission-group", "permission-tree")
            for (tag in permissionTags) {
                val declarations = root.getElementsByTagName(tag)
                for (index in 0 until declarations.length) {
                    val declaration = declarations.item(index) as? org.w3c.dom.Element ?: continue
                    val name = declaration.getAttribute("android:name")
                    if (name == originalPackage || name.startsWith("$originalPackage.")) {
                        declaration.setAttribute(
                            "android:name",
                            clonedPackage + name.removePrefix(originalPackage),
                        )
                    }
                }
            }

            val allElements = root.getElementsByTagName("*")
            val permissionAttributes = listOf(
                "android:permission",
                "android:readPermission",
                "android:writePermission",
            )
            for (index in 0 until allElements.length) {
                val element = allElements.item(index) as? org.w3c.dom.Element ?: continue
                for (attribute in permissionAttributes) {
                    if (!element.hasAttribute(attribute)) continue
                    val value = element.getAttribute(attribute)
                    if (value == originalPackage || value.startsWith("$originalPackage.")) {
                        element.setAttribute(
                            attribute,
                            clonedPackage + value.removePrefix(originalPackage),
                        )
                    }
                }
            }
        }
    }
}
