package dev.jaronline.samples.project.build

import dev.jaronline.gradle.project.build.BaseBuildPropertiesExtension
import org.gradle.api.artifacts.VersionCatalog

private lateinit var libs: VersionCatalog

private fun BaseBuildPropertiesExtension.versionLookupSample() {
	val javaVersion = versionLookup(libs, "java")
}

private fun BaseBuildPropertiesExtension.libraryLookupSample() {
	val junitJupiterApi = libraryLookup(libs, "junit.jupiter.api")
}

private fun BaseBuildPropertiesExtension.pluginLookupSample() {
	val dokka = pluginLookup(libs, "dokka")
}

private fun BaseBuildPropertiesExtension.bundleLookupSample() {
	val junitJupiter = bundleLookup(libs, "junit.jupiter")
}

private fun BaseBuildPropertiesExtension.findVersionCatalogSample() {
	val libs = findVersionCatalog("libs")
}
