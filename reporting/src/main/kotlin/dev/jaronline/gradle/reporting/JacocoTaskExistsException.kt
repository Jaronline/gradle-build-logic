package dev.jaronline.gradle.reporting

import dev.jaronline.internal.joinToString
import org.gradle.api.GradleException

/**
 * The exception that is thrown when a JaCoCo task already exists.
 *
 * @constructor Creates a new instance of this exception
 * @param taskType The type of task that already exists (e.g. report, coverage verification)
 * @param taskName The name of the task that already exists
 * @param alternatives Alternative methods that can be used to create a task with a custom name
 *
 * @author JaronZ
 * @since 0.14.0
 */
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
		/**
		 * Creates a new instance of this exception with "report" as taskType
		 *
		 * @param taskName The name of the task that already exists
		 * @param alternatives Alternative methods that can be used to create a task with a custom name
		 *
		 * @author JaronZ
		 * @since 0.14.0
		 */
		fun report(
			taskName: String,
			vararg alternatives: String,
		): JacocoTaskExistsException = JacocoTaskExistsException("report", taskName, *alternatives)

		/**
		 * Creates a new instance of this exception with "coverage verification" as taskType
		 *
		 * @param taskName The name of the task that already exists
		 * @param alternatives Alternative methods that can be used to create a task with a custom name
		 *
		 * @author JaronZ
		 * @since 0.14.0
		 */
		fun coverageVerification(
			taskName: String,
			vararg alternatives: String,
		): JacocoTaskExistsException = JacocoTaskExistsException("coverage verification", taskName, *alternatives)
	}
}
