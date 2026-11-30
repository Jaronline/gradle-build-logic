package dev.jaronline.gradle.reporting

import dev.jaronline.internal.capitalized
import org.gradle.api.Project
import org.gradle.api.tasks.TaskCollection
import org.gradle.api.tasks.TaskProvider
import org.gradle.api.tasks.testing.Test
import org.gradle.kotlin.dsl.the
import org.gradle.testing.jacoco.plugins.JacocoPluginExtension
import org.gradle.testing.jacoco.tasks.JacocoReport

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
