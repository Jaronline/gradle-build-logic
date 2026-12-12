package dev.jaronline.samples.kotlin

import dev.jaronline.gradle.kotlin.kotlin
import org.gradle.api.plugins.jvm.JvmComponentDependencies

@Suppress("UnstableApiUsage")
private fun JvmComponentDependencies.implementation(dependencyNotation: Any) {}

@Suppress("UnstableApiUsage")
private fun JvmComponentDependencies.kotlinSample() {
	implementation(kotlin("gradle-plugin", "2.4.21"))
}
