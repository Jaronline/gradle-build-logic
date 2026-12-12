package dev.jaronline.gradle.project

import org.gradle.api.Action
import org.gradle.api.artifacts.dsl.RepositoryHandler
import org.gradle.api.artifacts.repositories.MavenArtifactRepository
import org.gradle.kotlin.dsl.maven

/**
 * Configures a Jaronline Maven repository.
 *
 * @param repository The repository to use (available repositories: `releases`, `snapshots`)
 * @return The configured repository
 *
 * @author JaronZ
 * @since 0.4.0
 *
 * @sample dev.jaronline.samples.project.jaronlineReleasesSample
 * @sample dev.jaronline.samples.project.jaronlineSnapshotsSample
 */
fun RepositoryHandler.jaronline(repository: String): MavenArtifactRepository =
	maven("https://maven.jaronline.dev/$repository") {
		name = "jaronline"
	}

/**
 * Configures a Jaronline Maven repository.
 *
 * @param repository The repository to use (available repositories: `releases`, `snapshots`)
 * @param action The action to execute - can be used to further configure the repository
 * @return The configured repository
 *
 * @author JaronZ
 * @since 0.4.0
 *
 * @sample dev.jaronline.samples.project.jaronlineActionSample
 */
fun RepositoryHandler.jaronline(
	repository: String,
	action: Action<MavenArtifactRepository>,
): MavenArtifactRepository {
	val repo = jaronline(repository)
	action.execute(repo)
	return repo
}

/**
 * Configures a GitHub Packages Maven repository.
 *
 * @param owner The owner of the GitHub repository
 * @param repository The GitHub repository to use
 * @param action The action to execute - can be used to further configure the repository.
 * **Make sure to configure credentials here, these are required to access files from GitHub packages.**
 * @return The configured repository
 *
 * @author JaronZ
 * @since 0.4.0
 *
 * @sample dev.jaronline.samples.project.githubPackagesSample
 */
fun RepositoryHandler.githubPackages(
	owner: String,
	repository: String,
	action: Action<MavenArtifactRepository>,
): MavenArtifactRepository =
	maven("https://maven.pkg.github.com/$owner/$repository") {
		name = "githubPackages"
		action.execute(this)
	}

/**
 * Configures the BlameJared Maven repository.
 *
 * @return The configured repository
 *
 * @author JaronZ
 * @since 0.10.0
 */
fun RepositoryHandler.blameJared(): MavenArtifactRepository =
	maven("https://maven.blamejared.com/") {
		name = "blameJared"
	}

/**
 * Configures the BlameJared Maven repository.
 *
 * @param action The action to execute - can be used to further configure the repository.
 * @return The configured repository
 *
 * @author JaronZ
 * @since 0.10.0
 */
fun RepositoryHandler.blameJared(action: Action<MavenArtifactRepository>): MavenArtifactRepository {
	val repo = blameJared()
	action.execute(repo)
	return repo
}
