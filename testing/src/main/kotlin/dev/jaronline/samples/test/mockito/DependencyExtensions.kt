package dev.jaronline.samples.test.mockito

import dev.jaronline.gradle.test.mockito.mockito
import org.gradle.api.artifacts.dsl.DependencyHandler

private fun DependencyHandler.unversionedMockitoSample() {
	mockito("core")
}

private fun DependencyHandler.versionedMockitoSample() {
	mockito("core", "5.24.0")
}
