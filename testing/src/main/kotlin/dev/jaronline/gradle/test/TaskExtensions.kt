package dev.jaronline.gradle.test

import org.gradle.api.tasks.testing.Test
import org.gradle.api.tasks.testing.logging.TestExceptionFormat
import org.gradle.api.tasks.testing.logging.TestLogEvent

/**
 * Configures the test logging with default parameters.
 *
 * @receiver The Test task to configure test logging of
 *
 * @author JaronZ
 * @since 0.11.0
 */
fun Test.defaultTestLogging() {
	testLogging {
		events = setOf(TestLogEvent.FAILED)
		exceptionFormat = TestExceptionFormat.FULL
	}
}
