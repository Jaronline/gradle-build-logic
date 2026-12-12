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

/**
 * The base class for creating build properties extensions.
 *
 * @author JaronZ
 * @since 0.15.0
 */
abstract class BaseBuildPropertiesExtension
	@Inject
	constructor(
		private val providers: ProviderFactory,
		private val versionCatalogs: VersionCatalogsExtension?,
	) {
		@Suppress("unused")
		@Inject
		constructor(providers: ProviderFactory) : this(providers, null)

		/**
		 * Gets the Gradle property with the given name.
		 *
		 * @param propertyName The name of the property to get
		 * @return Provider containing the value of the property
		 *
		 * @author JaronZ
		 * @since 0.15.0
		 *
		 * @see ProviderFactory.gradleProperty
		 */
		fun gradleProperty(propertyName: String): Provider<String> = providers.gradleProperty(propertyName)

		/**
		 * Gets the environment variable with the given name.
		 *
		 * @param variableName The name of the variable to get
		 * @return Provider containing the value of the variable
		 *
		 * @author JaronZ
		 * @since 0.15.0
		 *
		 * @see ProviderFactory.environmentVariable
		 */
		fun environmentVariable(variableName: String): Provider<String> = providers.environmentVariable(variableName)

		/**
		 * Look for the version constraint with the given id in a version catalog.
		 *
		 * @param catalog The version catalog to look for the version in
		 * @param id The id of the version to look for
		 * @return The found version constraint
		 * @throws NoSuchElementException When the version constraint could not be found
		 *
		 * @author JaronZ
		 * @since 0.15.0
		 *
		 * @see VersionCatalog.findVersion
		 * @see GeoVersionConstraint
		 *
		 * @sample dev.jaronline.samples.project.build.versionLookupSample
		 */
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

		/**
		 * Look for the library with the given id in a version catalog.
		 *
		 * @param catalog The version catalog to look for the library in
		 * @param id The id of the library to look for
		 * @return The found library
		 * @throws NoSuchElementException When the library could not be found
		 *
		 * @author JaronZ
		 * @since 0.15.0
		 *
		 * @see VersionCatalog.findLibrary
		 *
		 * @sample dev.jaronline.samples.project.build.libraryLookupSample
		 */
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

		/**
		 * Look for the plugin with the given id in a version catalog.
		 *
		 * @param catalog The version catalog to look for the plugin in
		 * @param id The id of the plugin to look for
		 * @return The found plugin
		 * @throws NoSuchElementException When the plugin could not be found
		 *
		 * @author JaronZ
		 * @since 0.15.0
		 *
		 * @see VersionCatalog.findPlugin
		 *
		 * @sample dev.jaronline.samples.project.build.pluginLookupSample
		 */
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

		/**
		 * Look for the bundle with the given id in a version catalog.
		 *
		 * @param catalog The version catalog to look for the bundle in
		 * @param id The id of the bundle to look for
		 * @return The found bundle
		 * @throws NoSuchElementException When the bundle could not be found
		 *
		 * @author JaronZ
		 * @since 0.15.0
		 *
		 * @see VersionCatalog.findBundle
		 *
		 * @sample dev.jaronline.samples.project.build.bundleLookupSample
		 */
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

		/**
		 *  Looks for the version catalog with the given name.
		 *
		 *  @param name The name of the version catalog to look for
		 *  @return The found version catalog
		 *  @throws NoSuchElementException When the version catalog could not be found
		 *  @throws GradleException When the version catalogs extension is unavailable
		 *
		 *  @author JaronZ
		 *  @since 0.15.0
		 *
		 *  @see VersionCatalogsExtension.find
		 *
		 *  @sample dev.jaronline.samples.project.build.findVersionCatalogSample
		 */
		fun findVersionCatalog(name: String): VersionCatalog =
			versionCatalogs?.let {
				it.find(name).orElseThrow { NoSuchElementException("No version catalogue '$name' exists!") }
			} ?: throw GradleException("The version catalogs extension is unavailable!")

		private val String.catalogName: String
			get() {
				return this.replace(".", "-")
			}
	}
