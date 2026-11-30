package dev.jaronline.gradle.reporting

import org.gradle.api.Project
import org.gradle.kotlin.dsl.named
import org.gradle.kotlin.dsl.register
import org.gradle.kotlin.dsl.the
import org.gradle.kotlin.dsl.withType
import org.gradle.testing.jacoco.plugins.JacocoPluginExtension
import org.gradle.testing.jacoco.tasks.JacocoReport
import org.junit.jupiter.api.RepeatedTest
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertDoesNotThrow
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.Arguments
import org.junit.jupiter.params.provider.MethodSource
import java.util.stream.Stream
import kotlin.test.assertEquals
import kotlin.test.assertTrue
import org.gradle.api.tasks.testing.Test as TestTask

class JacocoReportTaskExtensionsTest : AbstractJacocoTaskExtensionsTest() {
	@ParameterizedTest(name = "test {0} with report that already exists throws JacocoTaskExistsException")
	@MethodSource("duplicateTaskCases")
	fun `test jacocoReportTask with report that already exists throws JacocoTaskExistsException`(
		caseName: String,
		expectedMessage: String,
		triggerAct: (project: Project) -> Unit,
	) {
		project.tasks.register<JacocoReport>("jacocoTestReport")

		val exception =
			assertThrows<JacocoTaskExistsException> {
				triggerAct(project)
			}
		assertEquals(expectedMessage, exception.message)
	}

	@ParameterizedTest(name = "test {0} without existing report does not throw")
	@MethodSource("nonThrowingCases")
	fun `test jacocoReportTask without existing report does not throw`(
		caseName: String,
		triggerAct: (project: Project) -> Unit,
	) {
		assertDoesNotThrow {
			triggerAct(project)
		}
	}

	@Test
	fun `test jacocoReportTask(TaskProvider) without existing report registers report correctly`() {
		val reportTask = project.jacocoReportTask(test).get()

		assertReportTaskWithoutExistingReportRegistersCorrectly(
			reportTask,
			"Generates code coverage report for the test task.",
			"test",
		) { dependsOn ->
			assertEquals(1, dependsOn.size)
			assertEquals(test, dependsOn.elementAt(0))
		}
	}

	@Test
	fun `test jacocoReportTask(Test) without existing report registers report correctly`() {
		val reportTask = project.jacocoReportTask(test.get()).get()

		assertReportTaskWithoutExistingReportRegistersCorrectly(
			reportTask,
			"Generates code coverage report for the test task.",
			"test",
		) { dependsOn ->
			assertEquals(1, dependsOn.size)
			assertEquals(test.get(), dependsOn.elementAt(0))
		}
	}

	@Test
	fun `test jacocoReportTask(String, TaskCollection) without existing report registers report correctly`() {
		val testTasks = project.tasks.withType<TestTask>()
		val reportTask = project.jacocoReportTask("jacocoTestReport", testTasks).get()

		assertReportTaskWithoutExistingReportRegistersCorrectly(
			reportTask,
			"Generates the jacocoTestReport code coverage report.",
			"jacocoTestReport",
		) { dependsOn ->
			assertEquals(1, dependsOn.size)
			assertEquals(testTasks, reportTask.dependsOn.elementAt(0))
		}
	}

	@RepeatedTest(5, failureThreshold = 1)
	fun `test jacocoReportTask(String, vararg TaskProvider) without existing report registers report correctly`() {
		val reportTask = project.jacocoReportTask("jacocoTestReport", test, integrationTest).get()

		assertReportTaskWithoutExistingReportRegistersCorrectly(
			reportTask,
			"Generates the jacocoTestReport code coverage report.",
			"jacocoTestReport",
		) { dependsOn ->
			assertEquals(2, dependsOn.size)
			assertTrue(reportTask.dependsOn.contains(test))
			assertTrue(reportTask.dependsOn.contains(integrationTest))
		}
	}

	@RepeatedTest(5, failureThreshold = 1)
	fun `test jacocoReportTask(String, vararg Test) without existing report registers report correctly`() {
		val reportTask = project.jacocoReportTask("jacocoTestReport", test.get(), integrationTest.get()).get()

		assertReportTaskWithoutExistingReportRegistersCorrectly(
			reportTask,
			"Generates the jacocoTestReport code coverage report.",
			"jacocoTestReport",
		) { dependsOn ->
			assertEquals(2, dependsOn.size)
			assertTrue(reportTask.dependsOn.contains(test.get()))
			assertTrue(reportTask.dependsOn.contains(integrationTest.get()))
		}
	}

	private fun assertReportTaskWithoutExistingReportRegistersCorrectly(
		reportTask: JacocoReport,
		expectedDescription: String,
		reportFolderName: String,
		assertDependsOn: (Set<Any>) -> Unit,
	) {
		assertBaseJacocoTaskWithoutExistingTaskRegistersCorrectly(
			reportTask,
			expectedDescription,
			assertDependsOn,
		)

		val jacoco = project.the<JacocoPluginExtension>()

		assertEquals(
			"${jacoco.reportsDirectory.get()}/$reportFolderName/html",
			reportTask.reports.html.outputLocation.asFile
				.get()
				.path,
		)
	}

	companion object {
		@JvmStatic
		fun duplicateTaskCases(): Stream<Arguments> =
			Stream.of(
				Arguments.of(
					"jacocoReportTask(TaskProvider<Test>)",
					"A jacoco report task with the name jacocoTestReport already exists!\n" +
						"You can register a jacoco report task with a custom name by using " +
						"jacocoReportTask(String, vararg TaskProvider<Test>) or jacocoReportTask(String, vararg Test)",
					{ project: Project -> project.jacocoReportTask(project.tasks.named<TestTask>("test")) },
				),
				Arguments.of(
					"jacocoReportTask(Test)",
					"A jacoco report task with the name jacocoTestReport already exists!\n" +
						"You can register a jacoco report task with a custom name by using " +
						"jacocoReportTask(String, vararg TaskProvider<Test>) or jacocoReportTask(String, vararg Test)",
					{ project: Project -> project.jacocoReportTask(project.tasks.named<TestTask>("test").get()) },
				),
				Arguments.of(
					"jacocoReportTask(String, TaskCollection<Test>)",
					"A jacoco report task with the name jacocoTestReport already exists!",
					{ project: Project ->
						project.jacocoReportTask("jacocoTestReport", project.tasks.withType<TestTask>())
					},
				),
				Arguments.of(
					"jacocoReportTask(String, vararg TaskProvider<Test>)",
					"A jacoco report task with the name jacocoTestReport already exists!",
					{ project: Project ->
						project.jacocoReportTask(
							"jacocoTestReport",
							project.tasks.named<TestTask>("test"),
							project.tasks.named<TestTask>("integrationTest"),
						)
					},
				),
				Arguments.of(
					"jacocoReportTask(String, vararg Test)",
					"A jacoco report task with the name jacocoTestReport already exists!",
					{ project: Project ->
						project.jacocoReportTask(
							"jacocoTestReport",
							project.tasks.named<TestTask>("test").get(),
							project.tasks.named<TestTask>("integrationTest").get(),
						)
					},
				),
			)

		@JvmStatic
		fun nonThrowingCases(): Stream<Arguments> =
			Stream.of(
				Arguments.of(
					"jacocoReportTask(TaskProvider<Test>)",
					{ project: Project -> project.jacocoReportTask(project.tasks.named<TestTask>("test")) },
				),
				Arguments.of(
					"jacocoReportTask(Test)",
					{ project: Project -> project.jacocoReportTask(project.tasks.named<TestTask>("test").get()) },
				),
				Arguments.of(
					"jacocoReportTask(String, TaskCollection<Test>)",
					{ project: Project ->
						project.jacocoReportTask("jacocoTestReport", project.tasks.withType<TestTask>())
					},
				),
				Arguments.of(
					"jacocoReportTask(String, vararg TaskProvider<Test>)",
					{ project: Project ->
						project.jacocoReportTask(
							"jacocoTestReport",
							project.tasks.named<TestTask>("test"),
							project.tasks.named<TestTask>("integrationTest"),
						)
					},
				),
				Arguments.of(
					"jacocoReportTask(String, vararg Test)",
					{ project: Project ->
						project.jacocoReportTask(
							"jacocoTestReport",
							project.tasks.named<TestTask>("test").get(),
							project.tasks.named<TestTask>("integrationTest").get(),
						)
					},
				),
			)
	}
}
