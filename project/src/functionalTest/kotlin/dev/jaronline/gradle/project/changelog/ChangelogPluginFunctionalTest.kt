package dev.jaronline.gradle.project.changelog

import org.gradle.testkit.runner.GradleRunner
import org.gradle.testkit.runner.TaskOutcome
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.io.TempDir
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.Arguments
import org.junit.jupiter.params.provider.MethodSource
import java.io.File
import java.util.stream.Stream
import kotlin.test.assertEquals

class ChangelogPluginFunctionalTest {
	@field:TempDir
	lateinit var projectDir: File

	private val settingsFile by lazy { projectDir.resolve("settings.gradle.kts") }
	private val buildFile by lazy { projectDir.resolve("build.gradle.kts") }
	private val changelogFile by lazy { projectDir.resolve("CHANGELOG.md") }

	@BeforeEach
	fun setup() {
		settingsFile.writeText("")
		buildFile.writeText(
			"""
			plugins {
				id("dev.jaronline.project.changelog")
			}
			
			""".trimIndent(),
		)
		changelogFile.writeText(
			"""
			# Changelog
			
			All notable changes to this project will be documented in this file.
			
			The format is based on [Keep a Changelog](https://keepachangelog.com/en/2.0.0/), and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).
			
			""".trimIndent(),
		)
	}

	@Test
	@DisplayName("GIVEN changelog has breaking change WHEN checking next version THEN bumps major version")
	fun `test breaking change bumps major version`() {
		buildFile.appendText(
			$$"""
			tasks.register("checkVersionBump") {
				doLast {
					val isMajorBump = spotlessChangelog.versionNext == "2.0.0"
					check(isMajorBump) { "Expected next version to be 2.0.0, but was ${spotlessChangelog.versionNext}" }
				}
			}
			""".trimIndent(),
		)
		changelogFile.appendText(
			"""
			
			## [Unreleased]
			
			### Added
			
			- **Breaking:** Initial release
			
			### Changed
			
			### Deprecated
			
			### Removed
			
			### Fixed
			
			### Security
			
			## [1.0.0] - 2026-10-31
			
			### Added
			
			- Kotlin project plugin
			- Base plugin for shared properties and extensions
			
			[Unreleased]: https://github.com/Jaronline/gradle-build-logic/compare/v1.0.0...HEAD
			[1.0.0]: https://github.com/Jaronline/gradle-build-logic/commits/v1.0.0
			""".trimIndent(),
		)

		val result =
			GradleRunner
				.create()
				.withProjectDir(projectDir)
				.withPluginClasspath()
				.withArguments("checkVersionBump")
				.forwardOutput()
				.build()

		assertEquals(TaskOutcome.SUCCESS, result.task(":checkVersionBump")?.outcome)
	}

	@ParameterizedTest
	@MethodSource("minorBumpCases")
	@DisplayName(
		"GIVEN changelog has minor change AND changelog has no breaking change WHEN checking next version " +
			"THEN bumps minor version",
	)
	fun `test minor change bumps minor version`(releaseNotes: String) {
		buildFile.appendText(
			$$"""
			tasks.register("checkVersionBump") {
				doLast {
					val isMinorBump = spotlessChangelog.versionNext == "1.1.0"
					check(isMinorBump) { "Expected next version to be 1.1.0, but was ${spotlessChangelog.versionNext}" }
				}
			}
			""".trimIndent(),
		)
		changelogFile.appendText(
			"""
			
			## [Unreleased]
			""".trimIndent() +
				"\n$releaseNotes\n" +
				"""
				## [1.0.0] - 2026-10-31
				
				### Added
				
				- Kotlin project plugin
				- Base plugin for shared properties and extensions
				
				[Unreleased]: https://github.com/Jaronline/gradle-build-logic/compare/v1.0.0...HEAD
				[1.0.0]: https://github.com/Jaronline/gradle-build-logic/commits/v1.0.0
				""".trimIndent(),
		)

		val result =
			GradleRunner
				.create()
				.withProjectDir(projectDir)
				.withPluginClasspath()
				.withArguments("checkVersionBump")
				.forwardOutput()
				.build()

		assertEquals(TaskOutcome.SUCCESS, result.task(":checkVersionBump")?.outcome)
	}

	companion object {
		@JvmStatic
		fun minorBumpCases(): Stream<Arguments> =
			Stream.of(
				Arguments.of(
					"""
					### Added
					
					- Formatting plugin with spotless
					
					### Changed
					
					### Deprecated
					
					### Removed
					
					- Kotlin extension for kotlin plugin
					
					### Fixed
					
					### Security
					""".trimIndent(),
				),
				Arguments.of(
					"""
					### Added

					- Publishing plugin with com.vanniktech.maven.publish plugin
					""".trimIndent(),
				),
				Arguments.of(
					"""
					### Added

					- Dependencies are now being generated in the .module and pom.xml file
					- MavenPomLicenseSpec.mitLicense methods as replacement to MavenPomLicense.mit()

					### Changed

					- Visibility modifier of MavenPomLicense.mit() is now private
					""".trimIndent(),
				),
				Arguments.of(
					"""
					### Added

					- README template plugin

					### Changed

					- Rename `dev.jaronline.project.subproject.dependencies` plugin to `dev.jaronline.project.subproject-dependencies`

					### Removed

					- Base Jaronline plugin (`dev.jaronline.project.base`)
					""".trimIndent(),
				),
				Arguments.of(
					"""
					### Deprecated
					
					- Some method
					""".trimIndent(),
				),
				Arguments.of(
					"""
					### Security
					
					- Some security issue <!-- semver:minor -->
					""".trimIndent(),
				),
			)
	}
}
