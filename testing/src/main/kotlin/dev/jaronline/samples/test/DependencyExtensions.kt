package dev.jaronline.samples.test

import dev.jaronline.gradle.test.junit
import dev.jaronline.gradle.test.junitJupiter
import dev.jaronline.gradle.test.junitPlatform
import org.gradle.api.artifacts.dsl.DependencyHandler

private fun DependencyHandler.unversionedJunitSample() {
	junit("vintage", "vintage-engine")
}

private fun DependencyHandler.versionedJunitSample() {
	junit("vintage", "vintage-engine", "6.1.3")
}

private fun DependencyHandler.unversionedJunitJupiterSample() {
	junitJupiter("api")
}

private fun DependencyHandler.versionedJunitJupiterSample() {
	junitJupiter("api", "6.1.3")
}

private fun DependencyHandler.unversionedJunitPlatformSample() {
	junitPlatform("launcher")
}

private fun DependencyHandler.versionedJunitPlatformSample() {
	junitPlatform("launcher", "6.1.3")
}
