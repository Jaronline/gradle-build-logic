package dev.jaronline.gradle.reporting

import org.gradle.api.Project
import org.gradle.api.provider.Provider
import org.gradle.api.tasks.TaskProvider
import org.gradle.kotlin.dsl.register
import org.gradle.kotlin.dsl.the
import org.gradle.testfixtures.ProjectBuilder
import org.gradle.testing.jacoco.plugins.JacocoPlugin
import org.gradle.testing.jacoco.plugins.JacocoTaskExtension
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertInstanceOf
import java.io.File
import kotlin.test.assertEquals
import org.gradle.api.tasks.testing.Test as TestTask

class TestCoverageDataActionTest {
	lateinit var project: Project
	lateinit var test: TaskProvider<TestTask>

	@BeforeEach
	fun setup() {
		project = ProjectBuilder.builder().build()
		project.pluginManager.apply(JacocoPlugin::class.java)
		test = project.tasks.register<TestTask>("test")
	}

	@Test
	fun `test execute adds jacoco destination file to testCoverageData`() {
		val testCoverageData = project.files()
		val destinationFile = test.map { it.the<JacocoTaskExtension>().destinationFile }
		val action = TestCoverageDataAction(testCoverageData)

		action.execute(test.get())

		assertEquals(1, testCoverageData.from.size)
		val from = testCoverageData.from.elementAt(0)
		assertInstanceOf<Provider<File>>(from)
		assertEquals(destinationFile.get(), from.get())
	}
}
