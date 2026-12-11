package dev.jaronline.gradle.reporting.aggregation

import org.gradle.api.provider.SetProperty

/**
 * @author JaronZ
 * @since 0.13.0
 */
abstract class JacocoAggregationExtension {
	/**
	 * Names of the test suites to aggregate. Defaults to using the `test` suite.
	 *
	 * @author JaronZ
	 * @since 0.13.0
	 *
	 * @see org.gradle.api.plugins.JvmTestSuitePlugin
	 * @see org.gradle.testing.base.TestSuite
	 * @see org.gradle.api.plugins.jvm.JvmTestSuite
	 */
	@Suppress("UnstableApiUsage")
	abstract val testSuites: SetProperty<String>

	init {
		testSuites.convention(setOf("test")).finalizeValueOnRead()
	}

	/**
	 * Adds a test suite to the test suites to aggregate.
	 *
	 * @param suiteName The name of the test suite to aggregate
	 *
	 * @author JaronZ
	 * @since 0.13.0
	 *
	 * @see org.gradle.api.plugins.JvmTestSuitePlugin
	 * @see org.gradle.testing.base.TestSuite
	 * @see org.gradle.api.plugins.jvm.JvmTestSuite
	 */
	@Suppress("UnstableApiUsage")
	fun testSuite(suiteName: String) {
		testSuites.add(suiteName)
	}

	/**
	 * Sets the test suites to aggregate.
	 *
	 * @param suiteNames The names of the test suites to aggregate
	 *
	 * @author JaronZ
	 * @since 0.13.0
	 *
	 * @see org.gradle.api.plugins.JvmTestSuitePlugin
	 * @see org.gradle.testing.base.TestSuite
	 * @see org.gradle.api.plugins.jvm.JvmTestSuite
	 */
	@Suppress("UnstableApiUsage")
	fun testSuites(vararg suiteNames: String) {
		testSuites.set(suiteNames.asIterable())
	}
}
