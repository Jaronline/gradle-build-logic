package dev.jaronline.gradle.project

import org.gradle.api.Action
import org.gradle.api.java.archives.Manifest
import org.gradle.jvm.tasks.Jar

/**
 * Configures the manifest with default attributes.
 *
 * The following attributes will be configured:
 * - Specification-Title: the [project name][org.gradle.api.Project.getName]
 * - Specification-Vendor: the given [vendor]
 * - Implementation-Title: the [project name][org.gradle.api.Project.getName]
 * - Implementation-Vendor: the given [vendor]
 *
 * @receiver The Jar task to configure the manifest of
 * @param vendor The vendor to configure
 * @param action The action to execute - can be used to further configure the manifest
 * @return The Jar task in which the manifest has been configured
 *
 * @author JaronZ
 * @since 0.17.0
 *
 * @sample dev.jaronline.samples.project.defaultManifestSample
 */
fun Jar.defaultManifest(
	vendor: String,
	action: Action<Manifest>? = null,
): Jar =
	manifest {
		attributes(
			mapOf(
				"Specification-Title" to project.name,
				"Specification-Vendor" to vendor,
				"Implementation-Title" to project.name,
				"Implementation-Vendor" to vendor,
			),
		)
		action?.execute(this)
	}

/**
 * Configures the manifest with default attributes.
 *
 * The following attributes will be configured:
 * - Specification-Title: the [project name][org.gradle.api.Project.getName]
 * - Specification-Vendor: the given [vendor]
 * - Specification-Version: the given [specificationVersion]
 * - Implementation-Title: the [project name][org.gradle.api.Project.getName]
 * - Implementation-Vendor: the given [vendor]
 * - Implementation-Version: the given [implementationVersion]
 *
 * @receiver The Jar task to configure the manifest of
 * @param vendor The vendor to configure
 * @param specificationVersion The specification version to configure
 * @param implementationVersion The implementation version to configure
 * @param action The action to execute - can be used to further configure the manifest
 * @return The Jar task in which the manifest has been configured
 *
 * @author JaronZ
 * @since 0.17.0
 *
 * @sample dev.jaronline.samples.project.multiVersionVersionedManifestSample
 */
fun Jar.versionedManifest(
	vendor: String,
	specificationVersion: String,
	implementationVersion: String,
	action: Action<Manifest>? = null,
): Jar =
	defaultManifest(vendor) {
		attributes(
			mapOf(
				"Specification-Version" to specificationVersion,
				"Implementation-Version" to implementationVersion,
			),
		)
		action?.execute(this)
	}

/**
 * Configures the manifest with default attributes.
 *
 * The following attributes will be configured:
 * - Specification-Title: the [project name][org.gradle.api.Project.getName]
 * - Specification-Vendor: the given [vendor]
 * - Specification-Version: the given [version]
 * - Implementation-Title: the [project name][org.gradle.api.Project.getName]
 * - Implementation-Vendor: the given [vendor]
 * - Implementation-Version: the given [version]
 *
 * @receiver The Jar task to configure the manifest of
 * @param vendor The vendor to configure
 * @param version The specification- and implementation version to configure
 * @param action The action to execute - can be used to further configure the manifest
 * @return The Jar task in which the manifest has been configured
 *
 * @author JaronZ
 * @since 0.17.0
 *
 * @sample dev.jaronline.samples.project.singleVersionVersionedManifestSample
 */
fun Jar.versionedManifest(
	vendor: String,
	version: String,
	action: Action<Manifest>? = null,
): Jar = versionedManifest(vendor, version, version, action)

/**
 * Configures the manifest with default attributes.
 *
 * Uses the project version as version. If no project version can be found, the root project's version is used.
 *
 * The following attributes will be configured:
 * - Specification-Title: the [project name][org.gradle.api.Project.getName]
 * - Specification-Vendor: the given [vendor]
 * - Specification-Version: the [(root) project version][org.gradle.api.Project.getVersion]
 * - Implementation-Title: the [project name][org.gradle.api.Project.getName]
 * - Implementation-Vendor: the given [vendor]
 * - Implementation-Version: the [(root) project version][org.gradle.api.Project.getVersion]
 *
 * @receiver The Jar task to configure the manifest of
 * @param vendor The vendor to configure
 * @param action The action to execute - can be used to further configure the manifest
 * @return The Jar task in which the manifest has been configured
 *
 * @author JaronZ
 * @since 0.17.0
 *
 * @sample dev.jaronline.samples.project.projectVersionVersionedManifestSample
 */
fun Jar.versionedManifest(
	vendor: String,
	action: Action<Manifest>? = null,
): Jar {
	val version = if (project.version != "unspecified") project.version else project.rootProject.version
	return versionedManifest(vendor, version.toString(), action)
}

/**
 * Configures the manifest with attributes for Jaronline projects.
 *
 * The following attributes will be configured:
 * - Specification-Title: the [project name][org.gradle.api.Project.getName]
 * - Specification-Vendor: jaronline
 * - Implementation-Title: the [project name][org.gradle.api.Project.getName]
 * - Implementation-Vendor: jaronline
 *
 * @receiver The Jar task to configure the manifest of
 * @param action The action to execute - can be used to further configure the manifest
 * @return The Jar task in which the manifest has been configured
 *
 * @author JaronZ
 * @since 0.17.0
 */
fun Jar.jaronlineManifest(action: Action<Manifest>? = null): Jar = defaultManifest("jaronline", action)

/**
 * Configures the manifest with attributes for Jaronline projects.
 *
 * The following attributes will be configured:
 * - Specification-Title: the [project name][org.gradle.api.Project.getName]
 * - Specification-Vendor: jaronline
 * - Specification-Version: the given [specificationVersion]
 * - Implementation-Title: the [project name][org.gradle.api.Project.getName]
 * - Implementation-Vendor: jaronline
 * - Implementation-Version: the given [implementationVersion]
 *
 * @receiver The Jar task to configure the manifest of
 * @param specificationVersion The specification version to configure
 * @param implementationVersion The implementation version to configure
 * @param action The action to execute - can be used to further configure the manifest
 * @return The Jar task in which the manifest has been configured
 *
 * @author JaronZ
 * @since 0.17.0
 *
 * @sample dev.jaronline.samples.project.multiVersionVersionedJaronlineManifestSample
 */
fun Jar.versionedJaronlineManifest(
	specificationVersion: String,
	implementationVersion: String,
	action: Action<Manifest>? = null,
): Jar = versionedManifest("jaronline", specificationVersion, implementationVersion, action)

/**
 * Configures the manifest with attributes for Jaronline projects.
 *
 * The following attributes will be configured:
 * - Specification-Title: the [project name][org.gradle.api.Project.getName]
 * - Specification-Vendor: jaronline
 * - Specification-Version: the given [version]
 * - Implementation-Title: the [project name][org.gradle.api.Project.getName]
 * - Implementation-Vendor: jaronline
 * - Implementation-Version: the given [version]
 *
 * @receiver The Jar task to configure the manifest of
 * @param version The specification- and implementation version to configure
 * @param action The action to execute - can be used to further configure the manifest
 * @return The Jar task in which the manifest has been configured
 *
 * @author JaronZ
 * @since 0.17.0
 *
 * @sample dev.jaronline.samples.project.singleVersionVersionedJaronlineManifestSample
 */
fun Jar.versionedJaronlineManifest(
	version: String,
	action: Action<Manifest>? = null,
): Jar = versionedManifest("jaronline", version, action)

/**
 * Configures the manifest with attributes for Jaronline projects.
 *
 * Uses the project version as version. If no project version can be found, the root project's version is used.
 *
 * The following attributes will be configured:
 * - Specification-Title: the [project name][org.gradle.api.Project.getName]
 * - Specification-Vendor: jaronline
 * - Specification-Version: the [(root) project version][org.gradle.api.Project.getVersion]
 * - Implementation-Title: the [project name][org.gradle.api.Project.getName]
 * - Implementation-Vendor: jaronline
 * - Implementation-Version: the [(root) project version][org.gradle.api.Project.getVersion]
 *
 * @receiver The Jar task to configure the manifest of
 * @param action The action to execute - can be used to further configure the manifest
 * @return The Jar task in which the manifest has been configured
 *
 * @author JaronZ
 * @since 0.17.0
 */
fun Jar.versionedJaronlineManifest(action: Action<Manifest>? = null): Jar = versionedManifest("jaronline", action)
