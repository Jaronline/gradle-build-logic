package dev.jaronline.gradle.project.changelog

import org.gradle.api.Project
import org.gradle.testfixtures.ProjectBuilder
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertDoesNotThrow
import org.junit.jupiter.api.assertNotNull
import com.diffplug.spotless.changelog.gradle.ChangelogPlugin as SpotlessChangelogPlugin
import org.jetbrains.changelog.ChangelogPlugin as JBChangelogPlugin

class ChangelogPluginTest {
	private lateinit var project: Project

	@BeforeEach
	fun setup() {
		project = ProjectBuilder.builder().build()
		assertDoesNotThrow {
			project.pluginManager.apply(ChangelogPlugin::class.java)
		}
	}

	@Test
	fun `test plugin applies correct plugins`() {
		assertNotNull(project.plugins.findPlugin(JBChangelogPlugin::class.java))
		assertNotNull(project.plugins.findPlugin(SpotlessChangelogPlugin::class.java))
	}
}
