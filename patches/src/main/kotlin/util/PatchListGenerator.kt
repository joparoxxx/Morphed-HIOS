package util

import app.morphe.patcher.patch.Patch
import app.morphe.patcher.patch.loadPatchesFromJar
import com.google.gson.GsonBuilder
import com.google.gson.JsonObject
import java.io.File
import java.util.jar.JarFile

fun main(args: Array<String>) {
    require(args.size == 1) { "Expected a patch bundle path." }
    val patchBundle = File(args[0])
    val version = JarFile(patchBundle).use {
        it.manifest?.mainAttributes?.getValue("Version")
    } ?: error("Patch bundle has no Version in its manifest: $patchBundle")
    val patches = loadPatchesFromJar(setOf(patchBundle))
    val json = JsonObject()
    json.addProperty("version", version)
    json.add("patches", GsonBuilder().serializeNulls().setPrettyPrinting().create().toJsonTree(
        patches.sortedBy { it.name }.map { patch ->
            mapOf(
                "name" to patch.name,
                "description" to patch.description,
                "default" to patch.default,
                "category" to patch.category,
                "compatiblePackages" to patch.compatibility?.map { compat ->
                    mapOf(
                        "packageName" to compat.packageName,
                        "name" to compat.name,
                        "description" to compat.description,
                        "apkFileType" to compat.apkFileType?.name,
                        "appIconColor" to compat.appIconColor,
                        "targets" to compat.targets.map { target ->
                            mapOf(
                                "version" to target.version,
                                "versionCodes" to target.versionCodes?.mapKeys { it.key.name },
                                "isExperimental" to target.isExperimental
                            )
                        }
                    )
                }
            )
        }
    ))
    File("../patches-list.json").writeText(GsonBuilder().setPrettyPrinting().create().toJson(json))
}
