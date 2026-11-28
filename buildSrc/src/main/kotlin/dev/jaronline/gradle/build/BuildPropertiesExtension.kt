package dev.jaronline.gradle.build

import org.gradle.api.Project
import org.gradle.api.artifacts.MinimalExternalModuleDependency
import org.gradle.api.artifacts.VersionCatalog
import org.gradle.api.artifacts.VersionCatalogsExtension
import org.gradle.api.provider.Provider
import org.gradle.kotlin.dsl.the

abstract class BuildPropertiesExtension(
	private val project: Project,
) {
	val libs = findVersionCatalog("libs")

	val vendor = gradleProperty("vendor")
	val groupId = gradleProperty("group_id")
	val githubUrl = gradleProperty("github_url")

	val projectName = gradleProperty("name")
	val projectDescription = gradleProperty("description")
	val projectInceptionYear = gradleProperty("inception_year")

	val projectVersion = gradleProperty("version")

	val javaVersion = versionLookup("java")

	val githubActor = environmentVariable("GITHUB_ACTOR").orNull
	val githubToken = environmentVariable("GITHUB_TOKEN").orNull

	fun gradleProperty(propertyName: String): Provider<String> = project.providers.gradleProperty(propertyName)

	fun environmentVariable(variableName: String): Provider<String> = project.providers.environmentVariable(variableName)

	fun versionLookup(id: String): GeoVersionConstraint =
		GeoVersionConstraint(
			project.provider {
				libs
					.findVersion(id)
					.orElseThrow {
						NoSuchElementException(
							"Version '${
								id.replace(
									'.',
									'-',
								)
							}' does not exist in version catalogue '${libs.name}'!",
						)
					}
			},
		)

	fun libraryLookup(id: String): Provider<MinimalExternalModuleDependency> =
		libs
			.findLibrary(id)
			.orElseThrow {
				NoSuchElementException(
					"Library '${
						id.replace(
							'.',
							'-',
						)
					}' does not exist in version catalogue '${libs.name}'!",
				)
			}

	fun findVersionCatalog(name: String): VersionCatalog =
		project.the<VersionCatalogsExtension>().find(name).orElseThrow {
			NoSuchElementException("No version catalogue '$name' exists!")
		}
}
