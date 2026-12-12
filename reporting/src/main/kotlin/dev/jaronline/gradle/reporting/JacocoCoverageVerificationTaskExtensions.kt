package dev.jaronline.gradle.reporting

import dev.jaronline.internal.capitalized
import org.gradle.api.Project
import org.gradle.api.tasks.TaskCollection
import org.gradle.api.tasks.TaskProvider
import org.gradle.api.tasks.testing.Test
import org.gradle.testing.jacoco.tasks.JacocoCoverageVerification
import org.gradle.testing.jacoco.tasks.JacocoReport

/**
 * Registers a JaCoCo coverage verification task using the provided Test task.
 *
 * @receiver The project to create the task in
 * @param testTask The Test task to use
 * @return The created JaCoCo coverage verification task
 * @throws org.gradle.api.GradleException When the jacoco plugin is not applied to the project
 * or the sourceSets extension cannot be found
 * @throws JacocoTaskExistsException When the task name is already in use by another task
 *
 * @author JaronZ
 * @since 0.13.0
 *
 * @see JacocoCoverageVerification
 *
 * @sample dev.jaronline.samples.reporting.jacocoCoverageVerificationTaskProviderSample
 */
fun Project.jacocoCoverageVerificationTask(testTask: TaskProvider<Test>): TaskProvider<JacocoCoverageVerification> {
	checkRequirements("jacocoCoverageVerificationTask(TaskProvider<Test>)")

	val verificationName = "jacoco${testTask.name.capitalized()}CoverageVerification"

	checkCoverageVerificationTaskExists(
		verificationName,
		"jacocoCoverageVerificationTask(String, vararg TaskProvider<Test>)",
		"jacocoCoverageVerificationTask(String, vararg Test)",
	)

	val testCoverageData = files()
	testTask.configure(TestCoverageDataAction(testCoverageData))

	return registerJacocoTask(
		verificationName,
		testCoverageData,
		testTask,
	) {
		description = "Verifies code coverage metrics based on specified rules for the ${testTask.name} task."
	}
}

/**
 * Registers a JaCoCo coverage verification task using the provided Test task.
 *
 * @receiver The project to create the task in
 * @param testTask The Test task to use
 * @return The created JaCoCo coverage verification task
 * @throws org.gradle.api.GradleException When the jacoco plugin is not applied to the project
 * or the sourceSets extension cannot be found
 * @throws JacocoTaskExistsException When the task name is already in use by another task
 *
 * @author JaronZ
 * @since 0.14.0
 *
 * @see JacocoCoverageVerification
 *
 * @sample dev.jaronline.samples.reporting.jacocoCoverageVerificationTaskTestSample
 */
fun Project.jacocoCoverageVerificationTask(testTask: Test): TaskProvider<JacocoCoverageVerification> {
	checkRequirements("jacocoCoverageVerificationTask(Test)")

	val verificationName = "jacoco${testTask.name.capitalized()}CoverageVerification"

	checkCoverageVerificationTaskExists(
		verificationName,
		"jacocoCoverageVerificationTask(String, vararg TaskProvider<Test>)",
		"jacocoCoverageVerificationTask(String, vararg Test)",
	)

	val testCoverageData = files()
	TestCoverageDataAction(testCoverageData).execute(testTask)

	return registerJacocoTask(
		verificationName,
		testCoverageData,
		testTask,
	) {
		description = "Verifies code coverage metrics based on specified rules for the ${testTask.name} task."
	}
}

/**
 * Registers a JaCoCo coverage verification task for multiple Test tasks.
 *
 * @receiver The project to create the task in
 * @param name The task name to use
 * @param testTasks The Test tasks to use
 * @return The created JaCoCo coverage verification task
 * @throws org.gradle.api.GradleException When the jacoco plugin is not applied to the project
 * or the sourceSets extension cannot be found
 * @throws JacocoTaskExistsException When the task name is already in use by another task
 *
 * @author JaronZ
 * @since 0.13.0
 *
 * @see JacocoCoverageVerification
 *
 * @sample dev.jaronline.samples.reporting.jacocoCoverageVerificationTaskCollectionSample
 */
fun Project.jacocoCoverageVerificationTask(
	name: String,
	testTasks: TaskCollection<Test>,
): TaskProvider<JacocoCoverageVerification> {
	checkRequirements("jacocoCoverageVerificationTask(String, TaskCollection<Test>)")
	checkCoverageVerificationTaskExists(name)

	val testCoverageData = files()
	testTasks.configureEach(TestCoverageDataAction(testCoverageData))

	return registerJacocoTask(
		name,
		testCoverageData,
		testTasks,
	) {
		description = "Verifies code coverage metrics based on specified rules for $name."
	}
}

/**
 * Registers a JaCoCo coverage verification task for multiple Test tasks.
 *
 * @receiver The project to create the task in
 * @param name The task name to use
 * @param testTasks The Test tasks to use
 * @return The created JaCoCo coverage verification task
 * @throws org.gradle.api.GradleException When the jacoco plugin is not applied to the project
 * or the sourceSets extension cannot be found
 * @throws JacocoTaskExistsException When the task name is already in use by another task
 *
 * @author JaronZ
 * @since 0.13.0
 *
 * @see JacocoCoverageVerification
 *
 * @sample dev.jaronline.samples.reporting.jacocoCoverageVerificationTaskVarargProviderSample
 */
fun Project.jacocoCoverageVerificationTask(
	name: String,
	vararg testTasks: TaskProvider<Test>,
): TaskProvider<JacocoCoverageVerification> {
	checkRequirements("jacocoCoverageVerificationTask(String, vararg TaskProvider<Test>)")
	checkCoverageVerificationTaskExists(name)

	val testCoverageData = files()
	testTasks.forEach {
		it.configure(TestCoverageDataAction(testCoverageData))
	}

	return registerJacocoTask(
		name,
		testCoverageData,
		*testTasks,
	) {
		description = "Verifies code coverage metrics based on specified rules for $name."
	}
}

/**
 * Registers a JaCoCo coverage verification task for multiple Test tasks.
 *
 * @receiver The project to create the task in
 * @param name The task name to use
 * @param testTasks The Test tasks to use
 * @return The created JaCoCo coverage verification task
 * @throws org.gradle.api.GradleException When the jacoco plugin is not applied to the project
 * or the sourceSets extension cannot be found
 * @throws JacocoTaskExistsException When the task name is already in use by another task
 *
 * @author JaronZ
 * @since 0.14.0
 *
 * @see JacocoCoverageVerification
 *
 * @sample dev.jaronline.samples.reporting.jacocoCoverageVerificationTaskVarargTestSample
 */
fun Project.jacocoCoverageVerificationTask(
	name: String,
	vararg testTasks: Test,
): TaskProvider<JacocoCoverageVerification> {
	checkRequirements("jacocoCoverageVerificationTask(String, vararg Test)")
	checkCoverageVerificationTaskExists(name)

	val testCoverageData = files()
	testTasks.forEach {
		TestCoverageDataAction(testCoverageData).execute(it)
	}

	return registerJacocoTask(
		name,
		testCoverageData,
		*testTasks,
	) {
		description = "Verifies code coverage metrics based on specified rules for $name."
	}
}

private fun Project.checkCoverageVerificationTaskExists(
	taskName: String,
	vararg alternatives: String,
) {
	if (tasks.findByName(taskName) != null) {
		throw JacocoTaskExistsException.coverageVerification(taskName, *alternatives)
	}
}
