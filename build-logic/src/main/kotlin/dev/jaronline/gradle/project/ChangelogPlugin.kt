package dev.jaronline.gradle.project

import com.diffplug.spotless.changelog.gradle.ChangelogExtension
import dev.jaronline.gradle.build.BuildPropertiesExtension
import dev.jaronline.gradle.build.BuildPropertiesPlugin
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.the
import org.jetbrains.changelog.ChangelogPluginExtension
import com.diffplug.spotless.changelog.gradle.ChangelogPlugin as SpotlessChangelogPlugin
import org.jetbrains.changelog.ChangelogPlugin as JBChangelogPlugin

class ChangelogPlugin : Plugin<Project> {
	override fun apply(project: Project): Unit =
		project.run {
			pluginManager.apply(BuildPropertiesPlugin::class.java)
			pluginManager.apply(JBChangelogPlugin::class.java)
			pluginManager.apply(SpotlessChangelogPlugin::class.java)

			val buildProperties = the<BuildPropertiesExtension>()

			extensions.configure<ChangelogPluginExtension> {
				versionPrefix.set(if (project == rootProject) "v" else "${project.name}@")
				introduction.set(
					"""
					All notable changes to this project will be documented in this file.
					
					The format is based on [Keep a Changelog](https://keepachangelog.com/en/2.0.0/), and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).
					""".trimIndent(),
				)
				repositoryUrl.set("https://${buildProperties.githubUrl.get()}")
				outputFile.set(file("release-notes.txt"))
			}

			extensions.configure<ChangelogExtension> {
				ifFoundBumpBreaking("- **Breaking:**")
				ifFoundBumpAdded(
					"### Added\n\n-",
					"### Changed\n\n-",
					"### Deprecated\n\n-",
					"### Removed\n\n-",
					"<!-- semver:minor -->",
				)
			}
		}
}
