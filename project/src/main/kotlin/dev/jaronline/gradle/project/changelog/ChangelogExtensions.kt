package dev.jaronline.gradle.project.changelog

import org.gradle.api.Project
import org.jetbrains.changelog.ChangelogPluginExtension
import java.io.File

/**
 * Configures the changelog to use the monorepo version prefix.
 * If the given project is the root project, the version prefix will be set to `"v"`,
 * otherwise the version prefix will be set to `"${project.name}@"`
 *
 * @receiver The changelog extension to configure the version prefix of
 * @param project The project to use for determining the version prefix
 *
 * @author JaronZ
 * @since 0.16.0
 *
 * @see Project.getRootProject
 * @see Project.getName
 */
fun ChangelogPluginExtension.monorepoVersionPrefix(project: Project) {
	versionPrefix.set(if (project == project.rootProject) "v" else "${project.name}@")
}

/**
 * The [Keep a Changelog](https://keepachangelog.com/en/2.0.0/) version that is used by default.
 *
 * @author JaronZ
 * @since 0.16.0
 */
const val KEEP_A_CHANGELOG_VERSION = "2.0.0"

/**
 * The [Semantic Versioning](https://semver.org/spec/v2.0.0.html) version that is used by default.
 *
 * @author JaronZ
 * @since 0.16.0
 */
const val SEMVER_VERSION = "v2.0.0"

/**
 * Creates the default [Keep a Changelog](https://keepachangelog.com/en/2.0.0/) introduction.
 *
 * @param version The [Keep a Changelog](https://keepachangelog.com/en/2.0.0/) version to use
 * @return The created [Keep a Changelog](https://keepachangelog.com/en/2.0.0/) introduction
 *
 * @author JaronZ
 * @since 0.16.0
 */
fun keepAChangelogIntroduction(version: String = KEEP_A_CHANGELOG_VERSION): String =
	"""
	All notable changes to this project will be documented in this file.
	
	The format is based on [Keep a Changelog](https://keepachangelog.com/en/$version/)
	""".trimIndent()

/**
 * Configures the changelog to use the default [Keep a Changelog](https://keepachangelog.com/en/2.0.0/) introduction.
 *
 * @receiver The changelog extension to configure the introduction of
 * @param keepAChangelogVersion The [Keep a Changelog](https://keepachangelog.com/en/2.0.0/) version to use
 *
 * @author JaronZ
 * @since 0.16.0
 *
 * @see keepAChangelogIntroduction
 * @see semverIntroduction
 */
fun ChangelogPluginExtension.baseIntroduction(keepAChangelogVersion: String = KEEP_A_CHANGELOG_VERSION) {
	introduction.set("${keepAChangelogIntroduction(keepAChangelogVersion)}.")
}

/**
 * Configures the changelog to use the default [Keep a Changelog](https://keepachangelog.com/en/2.0.0/) introduction
 * with [Semantic Versioning](https://semver.org/spec/v2.0.0.html).
 *
 * @receiver The changelog extension to configure the introduction of
 * @param keepAChangelogVersion The [Keep a Changelog](https://keepachangelog.com/en/2.0.0/) version to use
 * @param semanticVersioningVersion The [Semantic Versioning](https://semver.org/spec/v2.0.0.html) version to use
 *
 * @author JaronZ
 * @since 0.16.0
 *
 * @see keepAChangelogIntroduction
 * @see baseIntroduction
 */
fun ChangelogPluginExtension.semverIntroduction(
	keepAChangelogVersion: String = KEEP_A_CHANGELOG_VERSION,
	semanticVersioningVersion: String = SEMVER_VERSION,
) {
	introduction.set(
		"${keepAChangelogIntroduction(
			keepAChangelogVersion,
		)}, and this project adheres to [Semantic Versioning](https://semver.org/spec/$semanticVersioningVersion.html).",
	)
}

/**
 * Configures the changelog to use the default output file for release notes.
 *
 * @receiver The changelog extension to configure the output file of
 *
 * @author JaronZ
 * @since 0.16.0
 */
fun ChangelogPluginExtension.defaultReleaseNotesFile() {
	outputFile.set(File("release-notes.txt"))
}
