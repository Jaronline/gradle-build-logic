package dev.jaronline.gradle.project.changelog

import org.gradle.api.Project
import org.jetbrains.changelog.ChangelogPluginExtension
import java.io.File

fun ChangelogPluginExtension.monorepoVersionPrefix(project: Project) {
	versionPrefix.set(if (project == project.rootProject) "v" else "${project.name}@")
}

const val KEEP_A_CHANGELOG_VERSION = "2.0.0"
const val SEMVER_VERSION = "v2.0.0"

fun keepAChangelogIntroduction(version: String = KEEP_A_CHANGELOG_VERSION): String =
	"""
	All notable changes to this project will be documented in this file.
	
	The format is based on [Keep a Changelog](https://keepachangelog.com/en/$version/)
	""".trimIndent()

fun ChangelogPluginExtension.baseIntroduction(keepAChangelogVersion: String = KEEP_A_CHANGELOG_VERSION) {
	introduction.set("${keepAChangelogIntroduction(keepAChangelogVersion)}.")
}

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

fun ChangelogPluginExtension.defaultReleaseNotesFile() {
	outputFile.set(File("release-notes.txt"))
}
