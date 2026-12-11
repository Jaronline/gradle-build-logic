package dev.jaronline.gradle.test

import org.gradle.api.artifacts.dsl.DependencyHandler
import org.gradle.api.plugins.jvm.JvmComponentDependencies

/**
 * Creates the dependency notation for a JUnit library.
 *
 * @param group The JUnit group to append to org.junit
 * @param artifact The artifact name to append to junit-
 * @param version The version of the library
 * @return The JUnit dependency notation
 *
 * @author JaronZ
 * @since 0.11.0
 *
 * @sample dev.jaronline.samples.test.unversionedJunitSample
 * @sample dev.jaronline.samples.test.versionedJunitSample
 */
fun DependencyHandler.junit(
	group: String,
	artifact: String,
	version: String? = null,
): String = junitLibrary(group, artifact, version)

/**
 * Creates the dependency notation for a JUnit Jupiter library.
 *
 * @param artifact The artifact name to append to junit-jupiter-
 * @param version The version of the library
 * @return The JUnit Jupiter dependency notation
 *
 * @author JaronZ
 * @since 0.11.0
 *
 * @sample dev.jaronline.samples.test.unversionedJunitJupiterSample
 * @sample dev.jaronline.samples.test.versionedJunitJupiterSample
 */
fun DependencyHandler.junitJupiter(
	artifact: String,
	version: String? = null,
): String = junit("jupiter", "jupiter-$artifact", version)

/**
 * Creates the dependency notation for a JUnit Platform library.
 *
 * @param artifact The artifact name to append to junit-platform-
 * @param version The version of the library
 * @return The JUnit Platform dependency notation
 *
 * @author JaronZ
 * @since 0.11.0
 *
 * @sample dev.jaronline.samples.test.unversionedJunitPlatformSample
 * @sample dev.jaronline.samples.test.versionedJunitPlatformSample
 */
fun DependencyHandler.junitPlatform(
	artifact: String,
	version: String? = null,
): String = junit("platform", "platform-$artifact", version)

/**
 * Creates the dependency notation for a JUnit library.
 *
 * @param group The JUnit group to append to org.junit
 * @param artifact The artifact name to append to junit-
 * @param version The version of the library
 * @return The JUnit dependency notation
 *
 * @author JaronZ
 * @since 0.12.0
 *
 * @sample dev.jaronline.samples.test.unversionedJunitSample
 * @sample dev.jaronline.samples.test.versionedJunitSample
 */
@Suppress("UnstableApiUsage")
fun JvmComponentDependencies.junit(
	group: String,
	artifact: String,
	version: String? = null,
): String = junitLibrary(group, artifact, version)

/**
 * Creates the dependency notation for a JUnit Jupiter library.
 *
 * @param artifact The artifact name to append to junit-jupiter-
 * @param version The version of the library
 * @return The JUnit Jupiter dependency notation
 *
 * @author JaronZ
 * @since 0.12.0
 *
 * @sample dev.jaronline.samples.test.unversionedJunitJupiterSample
 * @sample dev.jaronline.samples.test.versionedJunitJupiterSample
 */
@Suppress("UnstableApiUsage")
fun JvmComponentDependencies.junitJupiter(
	artifact: String,
	version: String? = null,
): String = junit("jupiter", "jupiter-$artifact", version)

/**
 * Creates the dependency notation for a JUnit Platform library.
 *
 * @param artifact The artifact name to append to junit-platform-
 * @param version The version of the library
 * @return The JUnit Platform dependency notation
 *
 * @author JaronZ
 * @since 0.12.0
 *
 * @sample dev.jaronline.samples.test.unversionedJunitPlatformSample
 * @sample dev.jaronline.samples.test.versionedJunitPlatformSample
 */
@Suppress("UnstableApiUsage")
fun JvmComponentDependencies.junitPlatform(
	artifact: String,
	version: String? = null,
): String = junit("platform", "platform-$artifact", version)

/**
 * Creates the dependency notation for a JUnit library.
 *
 * @param group The JUnit group to append to org.junit
 * @param artifact The artifact name to append to junit-
 * @param version The version of the library
 * @return The JUnit dependency notation
 *
 * @author JaronZ
 * @since 0.11.0
 */
internal fun junitLibrary(
	group: String,
	artifact: String,
	version: String?,
): String = "org.junit.$group:junit-$artifact${version?.let { ":$it" } ?: ""}"
