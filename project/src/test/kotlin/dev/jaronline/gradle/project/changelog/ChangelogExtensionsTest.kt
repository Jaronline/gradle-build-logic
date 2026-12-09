package dev.jaronline.gradle.project.changelog

import org.gradle.api.Project
import org.gradle.kotlin.dsl.getByType
import org.gradle.testfixtures.ProjectBuilder
import org.jetbrains.changelog.ChangelogPlugin
import org.jetbrains.changelog.ChangelogPluginExtension
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertNotNull
import kotlin.test.assertEquals

class ChangelogExtensionsTest {
	private lateinit var project: Project
	private lateinit var subproject: Project
	private lateinit var extension: ChangelogPluginExtension

	@BeforeEach
	fun setup() {
		project = ProjectBuilder.builder().build()
		subproject =
			ProjectBuilder
				.builder()
				.withName("sub")
				.withParent(project)
				.build()
		project.pluginManager.apply(ChangelogPlugin::class.java)
		extension = project.extensions.getByType<ChangelogPluginExtension>()
	}

	@Test
	fun `test monorepoVersionPrefix with root project sets version correctly`() {
		extension.monorepoVersionPrefix(project)

		assertEquals("v", extension.versionPrefix.orNull)
	}

	@Test
	fun `test monorepoVersionPrefix with subproject sets version correctly`() {
		extension.monorepoVersionPrefix(subproject)

		assertEquals("sub@", extension.versionPrefix.orNull)
	}

	@Test
	fun `test keepAChangelogIntroduction with default version returns introduction correctly`() {
		val result = keepAChangelogIntroduction()

		assertEquals(
			"""
			All notable changes to this project will be documented in this file.
			
			The format is based on [Keep a Changelog](https://keepachangelog.com/en/$KEEP_A_CHANGELOG_VERSION/)
			""".trimIndent(),
			result,
		)
	}

	@Test
	fun `test keepAChangelogIntroduction with custom version returns introduction correctly`() {
		val result = keepAChangelogIntroduction("1.3.1")

		assertEquals(
			"""
			All notable changes to this project will be documented in this file.
			
			The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.3.1/)
			""".trimIndent(),
			result,
		)
	}

	@Test
	fun `test baseIntroduction with default version sets introduction correctly`() {
		extension.baseIntroduction()

		assertEquals(
			"""
			All notable changes to this project will be documented in this file.
			
			The format is based on [Keep a Changelog](https://keepachangelog.com/en/$KEEP_A_CHANGELOG_VERSION/).
			""".trimIndent(),
			extension.introduction.orNull,
		)
	}

	@Test
	fun `test baseIntroduction with custom version sets introduction correctly`() {
		extension.baseIntroduction("1.0.0")

		assertEquals(
			"""
			All notable changes to this project will be documented in this file.
			
			The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.0.0/).
			""".trimIndent(),
			extension.introduction.orNull,
		)
	}

	@Test
	fun `test semverIntroduction with default versions sets introduction correctly`() {
		extension.semverIntroduction()

		assertEquals(
			"""
			All notable changes to this project will be documented in this file.
			
			The format is based on [Keep a Changelog](https://keepachangelog.com/en/$KEEP_A_CHANGELOG_VERSION/), and this project adheres to [Semantic Versioning](https://semver.org/spec/$SEMVER_VERSION.html).
			""".trimIndent(),
			extension.introduction.orNull,
		)
	}

	@Test
	fun `test semverIntroduction with custom versions sets introduction correctly`() {
		extension.semverIntroduction("1.1.0", "v1.2.5")

		assertEquals(
			"""
			All notable changes to this project will be documented in this file.
			
			The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/), and this project adheres to [Semantic Versioning](https://semver.org/spec/v1.2.5.html).
			""".trimIndent(),
			extension.introduction.orNull,
		)
	}

	@Test
	fun `test defaultReleaseNotesFile sets outputFile correctly`() {
		extension.defaultReleaseNotesFile()

		val result = extension.outputFile.orNull

		assertNotNull(result)
		assertEquals("release-notes.txt", result.asFile.name)
	}
}
