package dev.jaronline.gradle.reporting

import dev.jaronline.internal.capitalized
import org.gradle.api.Project
import org.gradle.api.tasks.TaskCollection
import org.gradle.api.tasks.TaskProvider
import org.gradle.api.tasks.testing.Test
import org.gradle.testing.jacoco.tasks.JacocoCoverageVerification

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
