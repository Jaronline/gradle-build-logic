package dev.jaronline.gradle.kotlin

import org.gradle.api.plugins.jvm.JvmComponentDependencies

/**
 * Creates the dependency notation for a Kotlin module.
 *
 * @param module The module name to append to kotlin-
 * @param version The version of the library
 * @return The Kotlin dependency notation
 *
 * @author JaronZ
 * @since 0.12.0
 *
 * @see [org.gradle.kotlin.dsl.kotlin]
 *
 * @sample dev.jaronline.samples.kotlin.kotlinSample
 */
@Suppress("UnstableApiUsage")
fun JvmComponentDependencies.kotlin(
	module: String,
	version: String? = null,
): String = "org.jetbrains.kotlin:kotlin-$module${version?.let { ":$it" } ?: ""}"
