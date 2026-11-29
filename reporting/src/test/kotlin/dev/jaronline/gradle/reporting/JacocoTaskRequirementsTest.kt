package dev.jaronline.gradle.reporting

import org.gradle.api.GradleException
import org.gradle.api.Project
import org.gradle.api.internal.tasks.DefaultSourceSetContainer
import org.gradle.kotlin.dsl.newInstance
import org.gradle.testfixtures.ProjectBuilder
import org.gradle.testing.jacoco.plugins.JacocoPlugin
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertDoesNotThrow
import org.junit.jupiter.api.assertThrows
import kotlin.test.assertEquals

class JacocoTaskRequirementsTest {
	lateinit var project: Project

	@BeforeEach
	fun setup() {
		project = ProjectBuilder.builder().build()
	}

	@Test
	fun `test project without jacoco plugin throws GradleException`() {
		val exception =
			assertThrows<GradleException> {
				project.checkRequirements("someMethod()")
			}
		assertEquals(
			"someMethod() can only be used with the jacoco plugin enabled!",
			exception.message,
		)
	}

	@Test
	fun `test project with jacoco plugin without sourceSets extension throws GradleException`() {
		project.pluginManager.apply(JacocoPlugin::class.java)

		val exception =
			assertThrows<GradleException> {
				project.checkRequirements("someMethod()")
			}
		assertEquals(
			"someMethod() can only be used with the sourceSets extension!",
			exception.message,
		)
	}

	@Test
	fun `test project with jacoco plugin with sourceSets extension does not throw`() {
		project.pluginManager.apply(JacocoPlugin::class.java)
		project.extensions.add("sourceSets", project.objects.newInstance<DefaultSourceSetContainer>())

		assertDoesNotThrow {
			project.checkRequirements("someMethod()")
		}
	}
}
