package dev.jaronline.samples.project

import dev.jaronline.gradle.project.githubPackages
import dev.jaronline.gradle.project.jaronline
import org.gradle.api.artifacts.dsl.RepositoryHandler
import org.gradle.api.credentials.PasswordCredentials
import org.gradle.api.provider.ProviderFactory

private lateinit var providers: ProviderFactory

private fun RepositoryHandler.jaronlineReleasesSample() {
	jaronline("releases")
}

private fun RepositoryHandler.jaronlineSnapshotsSample() {
	jaronline("snapshots")
}

private fun RepositoryHandler.jaronlineActionSample() {
	jaronline("releases") {
		credentials(PasswordCredentials::class.java)
	}
}

private fun RepositoryHandler.githubPackagesSample() {
	githubPackages("Jaronline", "gradle-build-logic") {
		credentials {
			username = providers.environmentVariable("GITHUB_ACTOR").orNull
			password = providers.environmentVariable("GITHUB_TOKEN").orNull
		}
	}
}
