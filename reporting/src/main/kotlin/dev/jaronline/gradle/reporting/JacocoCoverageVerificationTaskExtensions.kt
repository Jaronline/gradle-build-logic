package dev.jaronline.gradle.reporting

import dev.jaronline.internal.capitalized
import org.gradle.api.Project
import org.gradle.api.tasks.SourceSetContainer
import org.gradle.api.tasks.TaskCollection
import org.gradle.api.tasks.TaskProvider
import org.gradle.api.tasks.testing.Test
import org.gradle.kotlin.dsl.register
import org.gradle.kotlin.dsl.the
import org.gradle.testing.jacoco.tasks.JacocoCoverageVerification

fun Project.jacocoCoverageVerificationTask(testTask: TaskProvider<Test>): TaskProvider<JacocoCoverageVerification> {
	checkRequirements("jacocoCoverageVerificationTask(TaskProvider<Test>)")

	val verificationName = "jacoco${testTask.name.capitalized()}CoverageVerification"

	if (tasks.findByName(verificationName) != null) {
		throw JacocoTaskExistsException(
			"coverage verification",
			verificationName,
			"jacocoCoverageVerificationTask(String, vararg TaskProvider<Test>)",
		)
	}

	val sourceSets = the<SourceSetContainer>()

	val testCoverageData = files()
	testTask.configure(TestCoverageDataAction(testCoverageData))

	return tasks.register<JacocoCoverageVerification>(verificationName) {
		group = "verification"
		description = "Verifies code coverage metrics based on specified rules for the ${testTask.name} task."

		dependsOn(testTask)
		executionData(testCoverageData)
		sourceSets(sourceSets.named("main").get())
	}
}

fun Project.jacocoCoverageVerificationTask(
	name: String,
	testTasks: TaskCollection<Test>,
): TaskProvider<JacocoCoverageVerification> {
	checkRequirements("jacocoCoverageVerificationTask(String, TaskCollection<Test>)")

	if (tasks.findByName(name) != null) {
		throw JacocoTaskExistsException(
			"coverage verification",
			name,
		)
	}

	val sourceSets = the<SourceSetContainer>()

	val testCoverageData = files()
	testTasks.configureEach(TestCoverageDataAction(testCoverageData))

	return tasks.register<JacocoCoverageVerification>(name) {
		group = "verification"
		description = "Verifies code coverage metrics based on specified rules for $name."

		dependsOn(testTasks)
		executionData(testCoverageData)
		sourceSets(sourceSets.named("main").get())
	}
}

fun Project.jacocoCoverageVerificationTask(
	name: String,
	vararg testTasks: TaskProvider<Test>,
): TaskProvider<JacocoCoverageVerification> {
	checkRequirements("jacocoCoverageVerificationTask(String, vararg TaskProvider<Test>)")

	if (tasks.findByName(name) != null) {
		throw JacocoTaskExistsException(
			"coverage verification",
			name,
		)
	}

	val sourceSets = the<SourceSetContainer>()

	val testCoverageData = files()
	testTasks.forEach {
		it.configure(TestCoverageDataAction(testCoverageData))
	}

	return tasks.register<JacocoCoverageVerification>(name) {
		group = "verification"
		description = "Verifies code coverage metrics based on specified rules for $name."

		dependsOn(*testTasks)
		executionData(testCoverageData)
		sourceSets(sourceSets.named("main").get())
	}
}
