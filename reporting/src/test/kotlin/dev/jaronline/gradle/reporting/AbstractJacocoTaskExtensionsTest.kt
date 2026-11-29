package dev.jaronline.gradle.reporting

import org.gradle.api.Action
import org.gradle.api.Project
import org.gradle.api.file.ConfigurableFileCollection
import org.gradle.api.internal.tasks.DefaultSourceSetContainer
import org.gradle.api.tasks.SourceSet
import org.gradle.api.tasks.SourceSetContainer
import org.gradle.api.tasks.TaskProvider
import org.gradle.api.tasks.testing.Test
import org.gradle.kotlin.dsl.newInstance
import org.gradle.kotlin.dsl.register
import org.gradle.testfixtures.ProjectBuilder
import org.gradle.testing.jacoco.plugins.JacocoPlugin
import org.gradle.testing.jacoco.tasks.JacocoReportBase
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.assertInstanceOf
import java.io.File
import java.util.concurrent.Callable
import kotlin.test.assertEquals

abstract class AbstractJacocoTaskExtensionsTest {
	protected lateinit var project: Project
	protected lateinit var test: TaskProvider<Test>
	protected lateinit var integrationTest: TaskProvider<Test>
	protected lateinit var mainSourceSet: SourceSet

	@BeforeEach
	fun setupBase() {
		project = ProjectBuilder.builder().build()

		project.pluginManager.apply(JacocoPlugin::class.java)
		project.extensions.add("sourceSets", project.objects.newInstance<DefaultSourceSetContainer>())
		project.extensions.configure(
			"sourceSets",
			Action<SourceSetContainer> {
				mainSourceSet = register("main").get()
			},
		)

		test = project.tasks.register<Test>("test")
		integrationTest = project.tasks.register<Test>("integrationTest")
	}

	protected fun assertBaseJacocoTaskWithoutExistingTaskRegistersCorrectly(
		task: JacocoReportBase,
		expectedDescription: String,
		assertDependsOn: (Set<Any>) -> Unit,
	) {
		assertEquals("verification", task.group)
		assertEquals(expectedDescription, task.description)

		assertDependsOn(task.dependsOn)

		assertEquals(1, task.executionData.from.size)
		assertInstanceOf<ConfigurableFileCollection>(task.executionData.from.elementAt(0))

		assertEquals(1, task.sourceDirectories.from.size)
		val sourceDirectoryElement = task.sourceDirectories.from.elementAt(0)
		assertInstanceOf<Callable<Set<File>>>(sourceDirectoryElement)
		val sourceDirectorySet = sourceDirectoryElement.call()
		assertEquals(mainSourceSet.allJava.srcDirs.size, sourceDirectorySet.size)

		assertEquals(1, task.classDirectories.from.size)
		assertEquals(mainSourceSet.output, task.classDirectories.from.elementAt(0))
	}
}
