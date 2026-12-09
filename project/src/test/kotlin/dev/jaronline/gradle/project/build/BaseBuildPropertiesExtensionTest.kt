package dev.jaronline.gradle.project.build

import org.gradle.api.GradleException
import org.gradle.api.Project
import org.gradle.api.artifacts.ExternalModuleDependencyBundle
import org.gradle.api.artifacts.MinimalExternalModuleDependency
import org.gradle.api.artifacts.VersionCatalog
import org.gradle.api.artifacts.VersionCatalogsExtension
import org.gradle.api.artifacts.VersionConstraint
import org.gradle.api.provider.Provider
import org.gradle.kotlin.dsl.create
import org.gradle.plugin.use.PluginDependency
import org.gradle.testfixtures.ProjectBuilder
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertDoesNotThrow
import org.junit.jupiter.api.assertThrows
import org.mockito.Mockito
import java.util.Optional
import kotlin.reflect.KClass
import kotlin.test.assertEquals

class BaseBuildPropertiesExtensionTest {
	private lateinit var project: Project
	private lateinit var versionCatalogs: VersionCatalogsExtension
	private lateinit var buildProperties: BaseBuildPropertiesExtension

	@BeforeEach
	fun setup() {
		project = ProjectBuilder.builder().build()
		versionCatalogs = Mockito.mock(VersionCatalogsExtension::class.java)
		buildProperties = project.extensions.create<BaseBuildPropertiesExtension>("buildProperties", versionCatalogs)
	}

	@Test
	fun `test versionLookup with version constraint does not throw`() {
		val catalog = Mockito.mock(VersionCatalog::class.java)
		val entry = Mockito.mock(VersionConstraint::class.java)
		Mockito
			.`when`(catalog.findVersion("junit.jupiter"))
			.thenReturn(Optional.of(entry))

		assertDoesNotThrow {
			buildProperties.versionLookup(catalog, "junit.jupiter").get()
		}
	}

	@Test
	fun `test versionLookup with version constraint returns correct version`() {
		val catalog = Mockito.mock(VersionCatalog::class.java)
		val entry = Mockito.mock(VersionConstraint::class.java)
		Mockito
			.`when`(catalog.findVersion("junit.jupiter"))
			.thenReturn(Optional.of(entry))

		val result = buildProperties.versionLookup(catalog, "junit.jupiter")

		assertEquals(entry, result.orNull)
	}

	@Test
	fun `test versionLookup without version constraint throws NoSuchElementException`() {
		assertLookupMissingThrows("Version", BaseBuildPropertiesExtension::versionLookup)
	}

	@Test
	fun `test libraryLookup with library does not throw`() {
		assertLookupDoesNotThrow(
			MinimalExternalModuleDependency::class,
			VersionCatalog::findLibrary,
			BaseBuildPropertiesExtension::libraryLookup,
		)
	}

	@Test
	fun `test libraryLookup with library returns correct library`() {
		assertLookupReturnsEntry(
			MinimalExternalModuleDependency::class,
			VersionCatalog::findLibrary,
			BaseBuildPropertiesExtension::libraryLookup,
		)
	}

	@Test
	fun `test libraryLookup without library throws NoSuchElementException`() {
		assertLookupMissingThrows("Library", BaseBuildPropertiesExtension::libraryLookup)
	}

	@Test
	fun `test pluginLookup with plugin does not throw`() {
		assertLookupDoesNotThrow(
			PluginDependency::class,
			VersionCatalog::findPlugin,
			BaseBuildPropertiesExtension::pluginLookup,
		)
	}

	@Test
	fun `test pluginLookup with plugin returns correct plugin`() {
		assertLookupReturnsEntry(
			PluginDependency::class,
			VersionCatalog::findPlugin,
			BaseBuildPropertiesExtension::pluginLookup,
		)
	}

	@Test
	fun `test pluginLookup without plugin throws NoSuchElementException`() {
		assertLookupMissingThrows("Plugin", BaseBuildPropertiesExtension::pluginLookup)
	}

	@Test
	fun `test bundleLookup with bundle does not throw`() {
		assertLookupDoesNotThrow(
			ExternalModuleDependencyBundle::class,
			VersionCatalog::findBundle,
			BaseBuildPropertiesExtension::bundleLookup,
		)
	}

	@Test
	fun `test bundleLookup with bundle returns correct bundle`() {
		assertLookupReturnsEntry(
			ExternalModuleDependencyBundle::class,
			VersionCatalog::findBundle,
			BaseBuildPropertiesExtension::bundleLookup,
		)
	}

	@Test
	fun `test bundleLookup without bundle throws NoSuchElementException`() {
		assertLookupMissingThrows("Bundle", BaseBuildPropertiesExtension::bundleLookup)
	}

	@Test
	fun `test findVersionCatalog with catalog does not throw`() {
		val catalog = Mockito.mock(VersionCatalog::class.java)
		Mockito.`when`(versionCatalogs.find("libs")).thenReturn(Optional.of(catalog))

		assertDoesNotThrow {
			buildProperties.findVersionCatalog("libs")
		}
	}

	@Test
	fun `test findVersionCatalog with catalog returns correct catalog`() {
		val catalog = Mockito.mock(VersionCatalog::class.java)
		Mockito.`when`(versionCatalogs.find("libs")).thenReturn(Optional.of(catalog))

		val result = buildProperties.findVersionCatalog("libs")

		assertEquals(catalog, result)
	}

	@Test
	fun `test findVersionCatalog without catalog throws NoSuchElementException`() {
		val ex =
			assertThrows<NoSuchElementException> {
				buildProperties.findVersionCatalog("libs")
			}
		assertEquals("No version catalogue 'libs' exists!", ex.message)
	}

	@Test
	fun `test findVersionCatalog without versionCatalogs extension throws GradleException`() {
		val buildProperties = project.extensions.create<BaseBuildPropertiesExtension>("buildPropertiesWOCatalogs")

		val ex =
			assertThrows<GradleException> {
				buildProperties.findVersionCatalog("libs")
			}
		assertEquals("The version catalogs extension is unavailable!", ex.message)
	}

	private inline fun <reified T : Any> assertLookupDoesNotThrow(
		entryClass: KClass<T>,
		noinline findEntry: VersionCatalog.(String) -> Optional<Provider<T>>,
		noinline lookup: BaseBuildPropertiesExtension.(VersionCatalog, String) -> Provider<T>,
	) {
		val catalog = Mockito.mock(VersionCatalog::class.java)
		val entry = Mockito.mock(entryClass.java)
		Mockito
			.`when`(catalog.findEntry("junit.jupiter"))
			.thenReturn(Optional.of(project.provider { entry }))

		assertDoesNotThrow {
			buildProperties.lookup(catalog, "junit.jupiter").get()
		}
	}

	private inline fun <reified T : Any> assertLookupReturnsEntry(
		entryClass: KClass<T>,
		noinline findEntry: VersionCatalog.(String) -> Optional<Provider<T>>,
		noinline lookup: BaseBuildPropertiesExtension.(VersionCatalog, String) -> Provider<T>,
	) {
		val catalog = Mockito.mock(VersionCatalog::class.java)
		val entry = Mockito.mock(entryClass.java)
		Mockito
			.`when`(catalog.findEntry("junit.jupiter"))
			.thenReturn(Optional.of(project.provider { entry }))

		val result = buildProperties.lookup(catalog, "junit.jupiter")

		assertEquals(entry, result.orNull)
	}

	private fun assertLookupMissingThrows(
		entryType: String,
		lookup: BaseBuildPropertiesExtension.(VersionCatalog, String) -> Provider<*>,
	) {
		val catalog = Mockito.mock(VersionCatalog::class.java)
		Mockito.`when`(catalog.name).thenReturn("libs")

		val ex =
			assertThrows<NoSuchElementException> {
				buildProperties.lookup(catalog, "junit.jupiter").get()
			}
		assertEquals("$entryType 'junit-jupiter' does not exist in version catalogue 'libs'!", ex.message)
	}
}
