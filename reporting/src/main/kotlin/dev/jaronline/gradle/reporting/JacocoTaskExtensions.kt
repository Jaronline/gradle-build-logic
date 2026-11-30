package dev.jaronline.gradle.reporting

import org.gradle.api.Project
import org.gradle.api.file.ConfigurableFileCollection
import org.gradle.api.tasks.SourceSetContainer
import org.gradle.api.tasks.TaskProvider
import org.gradle.kotlin.dsl.register
import org.gradle.kotlin.dsl.the
import org.gradle.testing.jacoco.tasks.JacocoReportBase

internal inline fun <reified T : JacocoReportBase> Project.registerJacocoTask(
	name: String,
	testCoverageData: ConfigurableFileCollection,
	vararg dependencies: Any,
	noinline configuration: T.() -> Unit,
): TaskProvider<T> {
	val sourceSets = the<SourceSetContainer>()

	return tasks.register<T>(name) {
		group = "verification"

		dependsOn(*dependencies)
		executionData(testCoverageData)
		sourceSets(sourceSets.named("main").get())

		configuration(this)
	}
}
