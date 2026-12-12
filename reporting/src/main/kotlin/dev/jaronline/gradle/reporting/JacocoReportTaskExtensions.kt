package dev.jaronline.gradle.reporting

import dev.jaronline.internal.capitalized
import org.gradle.api.Project
import org.gradle.api.tasks.TaskCollection
import org.gradle.api.tasks.TaskProvider
import org.gradle.api.tasks.testing.Test
import org.gradle.kotlin.dsl.the
import org.gradle.testing.jacoco.plugins.JacocoPluginExtension
import org.gradle.testing.jacoco.tasks.JacocoReport

/**
 * Registers a JaCoCo report task using the provided Test task.
 *
 * @receiver The project to create the task in
 * @param testTask The Test task to use
 * @return The created JaCoCo report task
 * @throws org.gradle.api.GradleException When the jacoco plugin is not applied to the project
 * or the sourceSets extension cannot be found
 * @throws JacocoTaskExistsException When the task name is already in use by another task
 *
 * @author JaronZ
 * @since 0.13.0
 *
 * @see JacocoReport
 *
 * @sample dev.jaronline.samples.reporting.jacocoReportTaskProviderSample
 */
fun Project.jacocoReportTask(testTask: TaskProvider<Test>): TaskProvider<JacocoReport> {
	checkRequirements("jacocoReportTask(TaskProvider<Test>)")

	val reportName = "jacoco${testTask.name.capitalized()}Report"

	checkReportTaskExists(
		reportName,
		"jacocoReportTask(String, vararg TaskProvider<Test>)",
		"jacocoReportTask(String, vararg Test)",
	)

	val jacoco = the<JacocoPluginExtension>()

	val testCoverageData = files()
	testTask.configure(TestCoverageDataAction(testCoverageData))

	return registerJacocoTask(
		reportName,
		testCoverageData,
		testTask,
	) {
		description = "Generates code coverage report for the ${testTask.name} task."

		reports {
			html.outputLocation.set(file("${jacoco.reportsDirectory.get()}/${testTask.name}/html"))
		}
	}
}

/**
 * Registers a JaCoCo report task using the provided Test task.
 *
 * @receiver The project to create the task in
 * @param testTask The Test task to use
 * @return The created JaCoCo report task
 * @throws org.gradle.api.GradleException When the jacoco plugin is not applied to the project
 * or the sourceSets extension cannot be found
 * @throws JacocoTaskExistsException When the task name is already in use by another task
 *
 * @author JaronZ
 * @since 0.14.0
 *
 * @see JacocoReport
 *
 * @sample dev.jaronline.samples.reporting.jacocoReportTaskTestSample
 */
fun Project.jacocoReportTask(testTask: Test): TaskProvider<JacocoReport> {
	checkRequirements("jacocoReportTask(Test)")

	val reportName = "jacoco${testTask.name.capitalized()}Report"

	checkReportTaskExists(
		reportName,
		"jacocoReportTask(String, vararg TaskProvider<Test>)",
		"jacocoReportTask(String, vararg Test)",
	)

	val jacoco = the<JacocoPluginExtension>()

	val testCoverageData = files()
	TestCoverageDataAction(testCoverageData).execute(testTask)

	return registerJacocoTask(
		reportName,
		testCoverageData,
		testTask,
	) {
		description = "Generates code coverage report for the ${testTask.name} task."

		reports {
			html.outputLocation.set(file("${jacoco.reportsDirectory.get()}/${testTask.name}/html"))
		}
	}
}

/**
 * Registers a JaCoCo report task for multiple Test tasks.
 *
 * @receiver The project to create the task in
 * @param name The task name to use
 * @param testTasks The Test tasks to use
 * @return The created JaCoCo report task
 * @throws org.gradle.api.GradleException When the jacoco plugin is not applied to the project
 * or the sourceSets extension cannot be found
 * @throws JacocoTaskExistsException When the task name is already in use by another task
 *
 * @author JaronZ
 * @since 0.13.0
 *
 * @see JacocoReport
 *
 * @sample dev.jaronline.samples.reporting.jacocoReportTaskCollectionSample
 */
fun Project.jacocoReportTask(
	name: String,
	testTasks: TaskCollection<Test>,
): TaskProvider<JacocoReport> {
	checkRequirements("jacocoReportTask(String, TaskCollection<Test>)")
	checkReportTaskExists(name)

	val testCoverageData = files()
	testTasks.configureEach(TestCoverageDataAction(testCoverageData))

	return registerJacocoTask(
		name,
		testCoverageData,
		testTasks,
	) {
		description = "Generates the $name code coverage report."
	}
}

/**
 * Registers a JaCoCo report task for multiple Test tasks.
 *
 * @receiver The project to create the task in
 * @param name The task name to use
 * @param testTasks The Test tasks to use
 * @return The created JaCoCo report task
 * @throws org.gradle.api.GradleException When the jacoco plugin is not applied to the project
 * or the sourceSets extension cannot be found
 * @throws JacocoTaskExistsException When the task name is already in use by another task
 *
 * @author JaronZ
 * @since 0.13.0
 *
 * @see JacocoReport
 *
 * @sample dev.jaronline.samples.reporting.jacocoReportTaskVarargProviderSample
 */
fun Project.jacocoReportTask(
	name: String,
	vararg testTasks: TaskProvider<Test>,
): TaskProvider<JacocoReport> {
	checkRequirements("jacocoReportTask(String, vararg TaskProvider<Test>)")
	checkReportTaskExists(name)

	val testCoverageData = files()
	testTasks.forEach {
		it.configure(TestCoverageDataAction(testCoverageData))
	}

	return registerJacocoTask(
		name,
		testCoverageData,
		*testTasks,
	) {
		description = "Generates the $name code coverage report."
	}
}

/**
 * Registers a JaCoCo report task for multiple Test tasks.
 *
 * @receiver The project to create the task in
 * @param name The task name to use
 * @param testTasks The Test tasks to use
 * @return The created JaCoCo report task
 * @throws org.gradle.api.GradleException When the jacoco plugin is not applied to the project
 * or the sourceSets extension cannot be found
 * @throws JacocoTaskExistsException When the task name is already in use by another task
 *
 * @author JaronZ
 * @since 0.14.0
 *
 * @see JacocoReport
 *
 * @sample dev.jaronline.samples.reporting.jacocoReportTaskVarargTestSample
 */
fun Project.jacocoReportTask(
	name: String,
	vararg testTasks: Test,
): TaskProvider<JacocoReport> {
	checkRequirements("jacocoReportTask(String, vararg Test)")
	checkReportTaskExists(name)

	val testCoverageData = files()
	testTasks.forEach {
		TestCoverageDataAction(testCoverageData).execute(it)
	}

	return registerJacocoTask(
		name,
		testCoverageData,
		*testTasks,
	) {
		description = "Generates the $name code coverage report."
	}
}

private fun Project.checkReportTaskExists(
	taskName: String,
	vararg alternatives: String,
) {
	if (tasks.findByName(taskName) != null) {
		throw JacocoTaskExistsException.report(taskName, *alternatives)
	}
}
