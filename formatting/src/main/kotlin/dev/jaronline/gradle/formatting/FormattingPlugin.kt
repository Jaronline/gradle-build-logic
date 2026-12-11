package dev.jaronline.gradle.formatting

import com.diffplug.gradle.spotless.BaseKotlinExtension
import com.diffplug.gradle.spotless.SpotlessPlugin
import net.mezzdev.gradle.spotless.SpotlessFormattingPlugin
import org.gradle.api.Plugin
import org.gradle.api.Project

/**
 * @author JaronZ
 * @since 0.2.0
 */
class FormattingPlugin : Plugin<Project> {
	override fun apply(project: Project): Unit =
		project.run {
			pluginManager.apply(SpotlessPlugin::class.java)
			pluginManager.apply(SpotlessFormattingPlugin::class.java)
		}
}

/**
 * Configures Spotless kotlin-based formatting to use the default rules for Jaronline projects.
 *
 * @author JaronZ
 * @since 0.2.0
 */
fun BaseKotlinExtension.baseJaronlineRules() {
	ktlint()
	leadingSpacesToTabs()
	endWithNewline()
}
