package dev.jaronline.gradle.project.build

import org.gradle.api.artifacts.VersionConstraint
import org.gradle.api.provider.Provider

/**
 * A version constraint provider that automatically determines the version and range from a version constraint.
 *
 * [Original source](https://github.com/bernie-g/geckolib/blob/main/buildSrc/src/main/kotlin/GeckoLibBuildPlugin.kt#L50-L78)
 *
 * @constructor Creates a new instance of this class that extends the given constraint
 * @param constraint The constraint to extend from and determine the version and range from
 *
 * @author Tslat
 * @since 0.15.0
 *
 * @see VersionConstraint
 */
class GeoVersionConstraint(
	private val constraint: Provider<VersionConstraint>,
) : Provider<VersionConstraint> by constraint {
	/**
	 * The determined version from the version constraint.
	 *
	 * [Original source](https://github.com/bernie-g/geckolib/blob/main/buildSrc/src/main/kotlin/GeckoLibBuildPlugin.kt#L51-L59)
	 *
	 * @author Tslat
	 * @since 0.15.0
	 *
	 * @see VersionConstraint.getPreferredVersion
	 * @see VersionConstraint.getRequiredVersion
	 */
	val version: String
		get() {
			val constraint = get()
			val version = constraint.preferredVersion

			if (version.isEmpty()) {
				return constraint.requiredVersion
			}

			return version
		}

	/**
	 * The determined range from the version constraint.
	 *
	 * [Original source](https://github.com/bernie-g/geckolib/blob/main/buildSrc/src/main/kotlin/GeckoLibBuildPlugin.kt#L61-L73)
	 *
	 * @throws IllegalArgumentException When the given version constraint does not have a required or strict version declared
	 *
	 * @author Tslat
	 * @since 0.15.0
	 *
	 * @see VersionConstraint.getRequiredVersion
	 * @see VersionConstraint.getStrictVersion
	 */
	val range: String
		get() {
			val constraint = get()
			var range = constraint.requiredVersion

			if (range.isEmpty()) {
				range = constraint.strictVersion

				if (range.isEmpty()) {
					throw IllegalArgumentException(
						"Version constraint '${constraint.displayName}' does not have a required or strict version declared!",
					)
				}
			}

			return range
		}

	/**
	 * [Original source](https://github.com/bernie-g/geckolib/blob/main/buildSrc/src/main/kotlin/GeckoLibBuildPlugin.kt#L75-L77)
	 *
	 * @author Tslat
	 * @since 0.15.0
	 */
	override fun toString(): String = version
}
