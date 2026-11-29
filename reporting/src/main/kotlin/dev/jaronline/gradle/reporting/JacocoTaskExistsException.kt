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
	)
