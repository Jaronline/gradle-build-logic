package dev.jaronline.gradle.test.mockito

import org.gradle.api.artifacts.dsl.DependencyHandler
import org.gradle.api.plugins.jvm.JvmComponentDependencies

/**
 * Creates the dependency notation for a Mockito library.
 *
 * @param artifact The artifact name to append to mockito-
 * @param version The version of the library
 * @return The Mockito dependency notation
 *
 * @author JaronZ
 * @since 0.11.0
 *
 * @sample dev.jaronline.samples.test.mockito.unversionedMockitoSample
 * @sample dev.jaronline.samples.test.mockito.versionedMockitoSample
 */
fun DependencyHandler.mockito(
	artifact: String,
	version: String? = null,
): String = mockitoLibrary(artifact, version)

/**
 * Creates the dependency notation for a Mockito library.
 *
 * @param artifact The artifact name to append to mockito-
 * @param version The version of the library
 * @return The Mockito dependency notation
 *
 * @author JaronZ
 * @since 0.12.0
 *
 * @sample dev.jaronline.samples.test.mockito.unversionedMockitoSample
 * @sample dev.jaronline.samples.test.mockito.versionedMockitoSample
 */
@Suppress("UnstableApiUsage")
fun JvmComponentDependencies.mockito(
	artifact: String,
	version: String? = null,
): String = mockitoLibrary(artifact, version)

/**
 * Creates the dependency notation for a Mockito library.
 *
 * @param artifact The artifact name to append to mockito-
 * @param version The version of the library
 * @return The Mockito dependency notation
 *
 * @author JaronZ
 * @since 0.11.0
 */
internal fun mockitoLibrary(
	artifact: String,
	version: String?,
): String = "org.mockito:mockito-$artifact${version?.let { ":$it" } ?: ""}"
