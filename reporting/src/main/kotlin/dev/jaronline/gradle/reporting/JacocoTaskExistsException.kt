package dev.jaronline.gradle.reporting

import dev.jaronline.internal.joinToString
import org.gradle.api.GradleException

class JacocoTaskExistsException(
	taskType: String,
	taskName: String,
	vararg alternatives: String,
) : GradleException(
		"A jacoco $taskType task with the name $taskName already exists!${
			alternatives.joinToString(
				", ",
				lastSeparator = " or ",
				prefix = "\nYou can register a jacoco $taskType task with a custom name by using ",
			)
		}",
	) {
	companion object {
		fun report(
			taskName: String,
			vararg alternatives: String,
		): JacocoTaskExistsException = JacocoTaskExistsException("report", taskName, *alternatives)

		fun coverageVerification(
			taskName: String,
			vararg alternatives: String,
		): JacocoTaskExistsException = JacocoTaskExistsException("coverage verification", taskName, *alternatives)
	}
}
