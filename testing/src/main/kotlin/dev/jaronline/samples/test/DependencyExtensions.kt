package dev.jaronline.samples.test

import dev.jaronline.gradle.test.junit
import dev.jaronline.gradle.test.junitJupiter
import dev.jaronline.gradle.test.junitPlatform
import org.gradle.api.artifacts.dsl.DependencyHandler

internal fun DependencyHandler.unversionedJunitSample() {
	junit("vintage", "vintage-engine")
}

internal fun DependencyHandler.versionedJunitSample() {
	junit("vintage", "vintage-engine", "6.1.3")
}

internal fun DependencyHandler.unversionedJunitJupiterSample() {
	junitJupiter("api")
}

internal fun DependencyHandler.versionedJunitJupiterSample() {
	junitJupiter("api", "6.1.3")
}

internal fun DependencyHandler.unversionedJunitPlatformSample() {
	junitPlatform("launcher")
}

internal fun DependencyHandler.versionedJunitPlatformSample() {
	junitPlatform("launcher", "6.1.3")
}
