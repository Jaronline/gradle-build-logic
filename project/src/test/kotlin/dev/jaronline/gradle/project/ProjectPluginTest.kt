package dev.jaronline.gradle.project

import org.gradle.api.Project
import org.gradle.api.plugins.JavaPlugin
import org.gradle.kotlin.dsl.getByType
import org.gradle.plugins.ide.eclipse.EclipsePlugin
import org.gradle.plugins.ide.idea.IdeaPlugin
import org.gradle.plugins.ide.idea.model.IdeaModel
import org.gradle.testfixtures.ProjectBuilder
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertDoesNotThrow
import org.junit.jupiter.api.assertNotNull
import kotlin.test.assertTrue

class ProjectPluginTest {
	private lateinit var project: Project

	@BeforeEach
	fun setup() {
		project = ProjectBuilder.builder().build()
		assertDoesNotThrow {
			project.pluginManager.apply(ProjectPlugin::class.java)
		}
	}

	@Test
	fun `test plugin applies correct plugins`() {
		assertNotNull(project.plugins.findPlugin(JavaPlugin::class.java))
		assertNotNull(project.plugins.findPlugin(IdeaPlugin::class.java))
		assertNotNull(project.plugins.findPlugin(EclipsePlugin::class.java))
	}

	@Test
	fun `test plugin adds correct IDEA excludeDirs`() {
		val idea = project.extensions.getByType<IdeaModel>()

		val result = idea.module.excludeDirs

		assertTrue(result.contains(project.file("build")))
		assertTrue(result.contains(project.file("out")))
		assertTrue(result.contains(project.file("logs")))
	}
}
