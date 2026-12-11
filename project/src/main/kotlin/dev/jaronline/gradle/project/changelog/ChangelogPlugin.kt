package dev.jaronline.gradle.project.changelog

import com.diffplug.spotless.changelog.gradle.ChangelogExtension
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure
import com.diffplug.spotless.changelog.gradle.ChangelogPlugin as SpotlessChangelogPlugin
import org.jetbrains.changelog.ChangelogPlugin as JBChangelogPlugin

/**
 * @author JaronZ
 * @since 0.16.0
 */
class ChangelogPlugin : Plugin<Project> {
	override fun apply(project: Project): Unit =
		project.run {
			pluginManager.apply(JBChangelogPlugin::class.java)
			pluginManager.apply(SpotlessChangelogPlugin::class.java)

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
