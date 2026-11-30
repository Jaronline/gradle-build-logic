package dev.jaronline.gradle.reporting

import org.gradle.api.Project
import org.gradle.kotlin.dsl.named
import org.gradle.kotlin.dsl.register
import org.gradle.kotlin.dsl.withType
import org.gradle.testing.jacoco.tasks.JacocoCoverageVerification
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

class JacocoCoverageVerificationExtensionsTest : AbstractJacocoTaskExtensionsTest() {
	@ParameterizedTest(name = "test {0} with verification that already exists throws JacocoTaskExistsException")
	@MethodSource("duplicateTaskCases")
	fun `test jacocoCoverageVerificationTask with verification that already exists throws JacocoTaskExistsException`(
		caseName: String,
		expectedMessage: String,
		triggerAct: (project: Project) -> Unit,
	) {
		project.tasks.register<JacocoCoverageVerification>("jacocoTestCoverageVerification")

		val exception =
			assertThrows<JacocoTaskExistsException> {
				triggerAct(project)
			}
		assertEquals(expectedMessage, exception.message)
	}

	@ParameterizedTest(name = "test {0} without existing verification does not throw")
	@MethodSource("nonThrowingCases")
	fun `test jacocoCoverageVerificationTask without existing verification does not throw`(
		caseName: String,
		triggerAct: (project: Project) -> Unit,
	) {
		assertDoesNotThrow {
			triggerAct(project)
		}
	}

	@Test
	fun `test jacocoCoverageVerificationTask(TaskProvider) without existing verification registers verification correctly`() {
		val verificationTask = project.jacocoCoverageVerificationTask(test).get()
		assertBaseJacocoTaskWithoutExistingTaskRegistersCorrectly(
			verificationTask,
			"Verifies code coverage metrics based on specified rules for the ${test.name} task.",
		) { dependsOn ->
			assertEquals(1, dependsOn.size)
			assertEquals(test, dependsOn.elementAt(0))
		}
	}

	@Test
	fun `test jacocoCoverageVerificationTask(Test) without existing verification registers verification correctly`() {
		val verificationTask = project.jacocoCoverageVerificationTask(test.get()).get()
		assertBaseJacocoTaskWithoutExistingTaskRegistersCorrectly(
			verificationTask,
			"Verifies code coverage metrics based on specified rules for the ${test.name} task.",
		) { dependsOn ->
			assertEquals(1, dependsOn.size)
			assertEquals(test.get(), dependsOn.elementAt(0))
		}
	}

	@Test
	fun `test jacocoCoverageVerificationTask(String, TaskCollection) without existing verification registers verification correctly`() {
		val testTasks = project.tasks.withType<TestTask>()
		val verificationTask = project.jacocoCoverageVerificationTask("jacocoTestCoverageVerification", testTasks).get()

		assertBaseJacocoTaskWithoutExistingTaskRegistersCorrectly(
			verificationTask,
			"Verifies code coverage metrics based on specified rules for jacocoTestCoverageVerification.",
		) { dependsOn ->
			assertEquals(1, dependsOn.size)
			assertEquals(testTasks, dependsOn.elementAt(0))
		}
	}

	@Suppress("ktlint:standard:max-line-length")
	@RepeatedTest(5, failureThreshold = 1)
	fun `test jacocoCoverageVerificationTask(String, vararg TaskProvider) without existing verification registers verification correctly`() {
		val verificationTask =
			project.jacocoCoverageVerificationTask("jacocoTestCoverageVerification", test, integrationTest).get()

		assertBaseJacocoTaskWithoutExistingTaskRegistersCorrectly(
			verificationTask,
			"Verifies code coverage metrics based on specified rules for jacocoTestCoverageVerification.",
		) { dependsOn ->
			assertEquals(2, dependsOn.size)
			assertTrue(dependsOn.contains(test))
			assertTrue(dependsOn.contains(integrationTest))
		}
	}

	@RepeatedTest(5, failureThreshold = 1)
	fun `test jacocoCoverageVerificationTask(String, vararg Test) without existing verification registers verification correctly`() {
		val verificationTask =
			project.jacocoCoverageVerificationTask("jacocoTestCoverageVerification", test.get(), integrationTest.get()).get()

		assertBaseJacocoTaskWithoutExistingTaskRegistersCorrectly(
			verificationTask,
			"Verifies code coverage metrics based on specified rules for jacocoTestCoverageVerification.",
		) { dependsOn ->
			assertEquals(2, dependsOn.size)
			assertTrue(dependsOn.contains(test.get()))
			assertTrue(dependsOn.contains(integrationTest.get()))
		}
	}

	companion object {
		@JvmStatic
		fun duplicateTaskCases(): Stream<Arguments> =
			Stream.of(
				Arguments.of(
					"jacocoCoverageVerificationTask(TaskProvider<Test>)",
					"A jacoco coverage verification task with the name jacocoTestCoverageVerification already exists!\n" +
						"You can register a jacoco coverage verification task with a custom name by using " +
						"jacocoCoverageVerificationTask(String, vararg TaskProvider<Test>) or jacocoCoverageVerificationTask(String, vararg Test)",
					{ project: Project -> project.jacocoCoverageVerificationTask(project.tasks.named<TestTask>("test")) },
				),
				Arguments.of(
					"jacocoCoverageVerificationTask(Test)",
					"A jacoco coverage verification task with the name jacocoTestCoverageVerification already exists!\n" +
						"You can register a jacoco coverage verification task with a custom name by using " +
						"jacocoCoverageVerificationTask(String, vararg TaskProvider<Test>) or jacocoCoverageVerificationTask(String, vararg Test)",
					{ project: Project -> project.jacocoCoverageVerificationTask(project.tasks.named<TestTask>("test").get()) },
				),
				Arguments.of(
					"jacocoCoverageVerificationTask(String, TaskCollection<Test>)",
					"A jacoco coverage verification task with the name jacocoTestCoverageVerification already exists!",
					{ project: Project ->
						project.jacocoCoverageVerificationTask(
							"jacocoTestCoverageVerification",
							project.tasks.withType<TestTask>(),
						)
					},
				),
				Arguments.of(
					"jacocoCoverageVerificationTask(String, vararg TaskProvider<Test>)",
					"A jacoco coverage verification task with the name jacocoTestCoverageVerification already exists!",
					{ project: Project ->
						project.jacocoCoverageVerificationTask(
							"jacocoTestCoverageVerification",
							project.tasks.named<TestTask>("test"),
							project.tasks.named<TestTask>("integrationTest"),
						)
					},
				),
				Arguments.of(
					"jacocoCoverageVerificationTask(String, vararg Test)",
					"A jacoco coverage verification task with the name jacocoTestCoverageVerification already exists!",
					{ project: Project ->
						project.jacocoCoverageVerificationTask(
							"jacocoTestCoverageVerification",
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
					"jacocoCoverageVerificationTask(TaskProvider<Test>)",
					{ project: Project -> project.jacocoCoverageVerificationTask(project.tasks.named<TestTask>("test")) },
				),
				Arguments.of(
					"jacocoCoverageVerificationTask(Test)",
					{ project: Project -> project.jacocoCoverageVerificationTask(project.tasks.named<TestTask>("test").get()) },
				),
				Arguments.of(
					"jacocoCoverageVerificationTask(String, TaskCollection<Test>)",
					{ project: Project ->
						project.jacocoCoverageVerificationTask(
							"jacocoTestCoverageVerification",
							project.tasks.withType<TestTask>(),
						)
					},
				),
				Arguments.of(
					"jacocoCoverageVerificationTask(String, vararg TaskProvider<Test>)",
					{ project: Project ->
						project.jacocoCoverageVerificationTask(
							"jacocoTestCoverageVerification",
							project.tasks.named<TestTask>("test"),
							project.tasks.named<TestTask>("integrationTest"),
						)
					},
				),
				Arguments.of(
					"jacocoCoverageVerificationTask(String, vararg Test)",
					{ project: Project ->
						project.jacocoCoverageVerificationTask(
							"jacocoTestCoverageVerification",
							project.tasks.named<TestTask>("test").get(),
							project.tasks.named<TestTask>("integrationTest").get(),
						)
					},
				),
			)
	}
}
