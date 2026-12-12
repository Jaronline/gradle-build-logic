package dev.jaronline.gradle.publish

import org.gradle.api.Action
import org.gradle.api.provider.Provider
import org.gradle.api.publish.maven.MavenPom
import org.gradle.api.publish.maven.MavenPomDeveloperSpec
import org.gradle.api.publish.maven.MavenPomLicense
import org.gradle.api.publish.maven.MavenPomLicenseSpec

/**
 * Adds the [MIT License](https://opensource.org/license/mit/) to the Maven POM.
 *
 * @receiver The Maven POM license spec to add the [MIT License](https://opensource.org/license/mit/) to
 *
 * @author JaronZ
 * @since 0.5.0
 *
 * @see MavenPomLicenseSpec.license
 */
fun MavenPomLicenseSpec.mitLicense() {
	license {
		mit()
	}
}

/**
 * Adds the [MIT License](https://opensource.org/license/mit/) to the Maven POM.
 *
 * @receiver The Maven POM license spec to add the [MIT License](https://opensource.org/license/mit/) to
 * @param action The action to execute - can be used to further configure the license
 *
 * @author JaronZ
 * @since 0.5.0
 *
 * @see MavenPomLicenseSpec.license
 */
fun MavenPomLicenseSpec.mitLicense(action: Action<MavenPomLicense>) {
	license {
		mit()
		action.execute(this)
	}
}

/**
 * Sets the license properties to the [MIT License](https://opensource.org/license/mit/).
 *
 * @receiver The Maven POM license to set the properties of
 *
 * @author JaronZ
 * @since 0.3.0
 */
private fun MavenPomLicense.mit() {
	name.set("MIT License")
	url.set("https://opensource.org/license/mit/")
}

/**
 * Adds [the jaronline developer](https://github.com/JaronZ) to the Maven POM.
 *
 * @receiver The Maven POM developer spec to add [the jaronline developer](https://github.com/JaronZ) to
 *
 * @author JaronZ
 * @since 0.3.0
 *
 * @see MavenPomDeveloperSpec.developer
 */
fun MavenPomDeveloperSpec.jaronlineDeveloper() {
	developer {
		id.set("jaronline")
		name.set("Jaron Zijlstra")
		url.set("https://github.com/JaronZ")
		email.set("info@jaronline.dev")
		organization.set("Jaronline")
		organizationUrl.set("https://github.com/Jaronline")
	}
}

/**
 * Sets the source control manager in the Maven POM to a git repository.
 *
 * @receiver The Maven POM to set the source control manager in
 * @param repository The git repository to use (usually formatted as `owner/repository`)
 *
 * @author JaronZ
 * @since 0.3.0
 *
 * @see MavenPom.scm
 *
 * @sample dev.jaronline.samples.publish.gitScmSample
 */
fun MavenPom.gitScm(repository: Provider<String>) {
	scm {
		url.set(repository.map { "https://$it/" })
		connection.set(repository.map { "scm:git:git://$it.git" })
		developerConnection.set(repository.map { "scm:git:ssh://git@$it.git" })
	}
}
