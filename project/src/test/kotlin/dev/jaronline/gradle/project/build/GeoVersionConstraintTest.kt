package dev.jaronline.gradle.project.build

import org.gradle.api.Project
import org.gradle.api.artifacts.VersionConstraint
import org.gradle.testfixtures.ProjectBuilder
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.Arguments
import org.junit.jupiter.params.provider.MethodSource
import org.mockito.Mockito
import java.util.stream.Stream
import kotlin.test.assertEquals

class GeoVersionConstraintTest {
	private lateinit var project: Project

	@BeforeEach
	fun setup() {
		project = ProjectBuilder.builder().build()
	}

	@ParameterizedTest
	@MethodSource("versionCases")
	fun `test version returns expected version`(
		expected: String,
		constraint: VersionConstraint,
	) {
		val sut = GeoVersionConstraint(project.provider { constraint })

		val result = sut.version

		assertEquals(expected, result)
	}

	@ParameterizedTest
	@MethodSource("rangeCases")
	fun `test range returns expected range`(
		expected: String,
		constraint: VersionConstraint,
	) {
		val sut = GeoVersionConstraint(project.provider { constraint })

		val result = sut.range

		assertEquals(expected, result)
	}

	@Test
	fun `test range throws IllegalArgumentException`() {
		val constraint = createConstraint(displayName = "java", requiredVersion = "", strictVersion = "")
		val sut = GeoVersionConstraint(project.provider { constraint })

		val ex =
			assertThrows<IllegalArgumentException> {
				sut.range
			}
		assertEquals(
			"Version constraint 'java' does not have a required or strict version declared!",
			ex.message,
		)
	}

	@ParameterizedTest
	@MethodSource("versionCases")
	fun `test toString returns version`(
		expected: String,
		constraint: VersionConstraint,
	) {
		val sut = GeoVersionConstraint(project.provider { constraint })

		val result = sut.toString()

		assertEquals(expected, result)
	}

	companion object {
		@JvmStatic
		fun versionCases(): Stream<Arguments> =
			Stream.of(
				Arguments.of("0.11.3", createConstraint(preferredVersion = "0.11.3")),
				Arguments.of("1.3.5", createConstraint(preferredVersion = "", requiredVersion = "1.3.5")),
			)

		@JvmStatic
		fun rangeCases(): Stream<Arguments> =
			Stream.of(
				Arguments.of("1.11.5", createConstraint(requiredVersion = "1.11.5")),
				Arguments.of("[16.3.5]", createConstraint(requiredVersion = "", strictVersion = "[16.3.5]")),
			)

		private fun createConstraint(
			displayName: String? = null,
			requiredVersion: String? = null,
			preferredVersion: String? = null,
			strictVersion: String? = null,
		): VersionConstraint {
			val constraint = Mockito.mock(VersionConstraint::class.java)
			if (displayName != null) {
				Mockito.`when`(constraint.displayName).thenReturn(displayName)
			}
			if (requiredVersion != null) {
				Mockito.`when`(constraint.requiredVersion).thenReturn(requiredVersion)
			}
			if (preferredVersion != null) {
				Mockito.`when`(constraint.preferredVersion).thenReturn(preferredVersion)
			}
			if (strictVersion != null) {
				Mockito.`when`(constraint.strictVersion).thenReturn(strictVersion)
			}
			return constraint
		}
	}
}
