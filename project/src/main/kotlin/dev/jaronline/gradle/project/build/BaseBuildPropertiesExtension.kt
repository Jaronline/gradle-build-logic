package dev.jaronline.gradle.project.build

import org.gradle.api.GradleException
import org.gradle.api.artifacts.ExternalModuleDependencyBundle
import org.gradle.api.artifacts.MinimalExternalModuleDependency
import org.gradle.api.artifacts.VersionCatalog
import org.gradle.api.artifacts.VersionCatalogsExtension
import org.gradle.api.provider.Provider
import org.gradle.api.provider.ProviderFactory
import org.gradle.plugin.use.PluginDependency
import javax.inject.Inject

abstract class BaseBuildPropertiesExtension
	@Inject
	constructor(
		private val providers: ProviderFactory,
		private val versionCatalogs: VersionCatalogsExtension?,
	) {
		@Suppress("unused")
		@Inject
		constructor(providers: ProviderFactory) : this(providers, null)

		fun gradleProperty(propertyName: String): Provider<String> = providers.gradleProperty(propertyName)

		fun environmentVariable(variableName: String): Provider<String> = providers.environmentVariable(variableName)

		fun versionLookup(
			catalog: VersionCatalog,
			id: String,
		): GeoVersionConstraint =
			GeoVersionConstraint(
				providers.provider {
					catalog
						.findVersion(id)
						.orElseThrow {
							NoSuchElementException(
								"Version '${id.catalogName}' does not exist in version catalogue '${catalog.name}'!",
							)
						}
				},
			)

		fun libraryLookup(
			catalog: VersionCatalog,
			id: String,
		): Provider<MinimalExternalModuleDependency> =
			catalog
				.findLibrary(id)
				.orElseThrow {
					NoSuchElementException(
						"Library '${id.catalogName}' does not exist in version catalogue '${catalog.name}'!",
					)
				}

		fun pluginLookup(
			catalog: VersionCatalog,
			id: String,
		): Provider<PluginDependency> =
			catalog
				.findPlugin(id)
				.orElseThrow {
					NoSuchElementException(
						"Plugin '${id.catalogName}' does not exist in version catalogue '${catalog.name}'!",
					)
				}

		fun bundleLookup(
			catalog: VersionCatalog,
			id: String,
		): Provider<ExternalModuleDependencyBundle> =
			catalog
				.findBundle(id)
				.orElseThrow {
					NoSuchElementException(
						"Bundle '${id.catalogName}' does not exist in version catalogue '${catalog.name}'!",
					)
				}

		fun findVersionCatalog(name: String): VersionCatalog =
			versionCatalogs?.let {
				it.find(name).orElseThrow { NoSuchElementException("No version catalogue '$name' exists!") }
			} ?: throw GradleException("The version catalogs extension is unavailable!")

		private val String.catalogName: String
			get() {
				return this.replace(".", "-")
			}
	}
