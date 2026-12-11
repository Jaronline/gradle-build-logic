package dev.jaronline.gradle.test.mockito

import org.gradle.api.provider.Property
import org.gradle.api.provider.Provider

internal const val DEFAULT_MOCKITO_VERSION = "5.24.0"

/**
 * @author JaronZ
 * @since 0.11.0
 */
abstract class MockitoExtension {
	/**
	 * The [Mockito](https://site.mockito.org) version to use.
	 * Defaults to [DEFAULT_MOCKITO_VERSION].
	 *
	 * @author JaronZ
	 * @since 0.11.0
	 */
	abstract val version: Property<String>

	init {
		version.convention(DEFAULT_MOCKITO_VERSION)
	}

	/**
	 * Creates the dependency notation for a [Mockito](https://site.mockito.org) library. Uses the provided [extension version][version] as [Mockito](https://site.mockito.org) version.
	 *
	 * @param artifact The artifact name to append to mockito-
	 * @return A provider containing the Mockito dependency notation
	 *
	 * @author JaronZ
	 * @since 0.11.0
	 *
	 * @sample dev.jaronline.samples.test.mockito.librarySample
	 */
	fun library(artifact: String): Provider<String> = version.map { mockitoLibrary(artifact, it) }
}
