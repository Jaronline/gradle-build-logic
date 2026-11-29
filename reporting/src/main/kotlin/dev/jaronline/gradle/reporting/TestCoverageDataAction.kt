package dev.jaronline.gradle.reporting

import org.gradle.api.Action
import org.gradle.api.file.ConfigurableFileCollection
import org.gradle.api.tasks.testing.Test
import org.gradle.kotlin.dsl.getByType
import org.gradle.testing.jacoco.plugins.JacocoTaskExtension

internal class TestCoverageDataAction(
	private val testCoverageData: ConfigurableFileCollection,
) : Action<Test> {
	override fun execute(task: Test) {
		val jacocoExt = task.extensions.getByType<JacocoTaskExtension>()
		testCoverageData.from(task.project.provider { jacocoExt.destinationFile })
	}
}
