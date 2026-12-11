package dev.jaronline.gradle.project

import org.gradle.api.Project
import org.gradle.api.tasks.TaskProvider
import org.gradle.jvm.tasks.Jar
import org.gradle.kotlin.dsl.named
import org.gradle.kotlin.dsl.register
import org.gradle.testfixtures.ProjectBuilder
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.Arguments
import org.junit.jupiter.params.provider.MethodSource
import java.util.stream.Stream
import kotlin.test.assertEquals

class TaskExtensionsTest {
	private lateinit var project: Project
	private lateinit var subproject: Project

	@BeforeEach
	fun setup() {
		project =
			ProjectBuilder
				.builder()
				.withName("root-project")
				.build()
		subproject =
			ProjectBuilder
				.builder()
				.withName("subproject")
				.withParent(project)
				.build()
		project.tasks.register<Jar>("jar")
		project.tasks.register<Jar>("sourcesJar")
		project.tasks.register<Jar>("javadocJar")
		subproject.tasks.register<Jar>("jar")
		subproject.tasks.register<Jar>("sourcesJar")
		subproject.tasks.register<Jar>("javadocJar")
	}

	@ParameterizedTest
	@MethodSource("manifestCases")
	fun `test defaultManifest without action configures manifest correctly`(
		jarProvider: (Project, Project) -> TaskProvider<Jar>,
		specTitle: String,
		implTitle: String,
	) {
		testManifestConfiguration(
			jarProvider,
			{ jar -> jar.defaultManifest("vendor") },
			specTitle,
			implTitle,
			"vendor",
		)
	}

	@ParameterizedTest
	@MethodSource("manifestCases")
	fun `test defaultManifest with action configures manifest correctly`(
		jarProvider: (Project, Project) -> TaskProvider<Jar>,
		specTitle: String,
		implTitle: String,
	) {
		testManifestConfiguration(
			jarProvider,
			{ jar ->
				jar.defaultManifest("vendor") {
					attributes(
						mapOf(
							"Name" to "dev/jaronline/gradle",
						),
					)
				}
			},
			specTitle,
			implTitle,
			"vendor",
			mapOf(
				"Name" to "dev/jaronline/gradle",
			),
		)
	}

	@ParameterizedTest
	@MethodSource("manifestCases")
	fun `test multi-version versionedManifest without action configures manifest correctly`(
		jarProvider: (Project, Project) -> TaskProvider<Jar>,
		specTitle: String,
		implTitle: String,
	) {
		testManifestConfiguration(
			jarProvider,
			{ jar -> jar.versionedManifest("vendor", "1.3.2", "4.2") },
			specTitle,
			implTitle,
			"vendor",
			mapOf(
				"Specification-Version" to "1.3.2",
				"Implementation-Version" to "4.2",
			),
		)
	}

	@ParameterizedTest
	@MethodSource("manifestCases")
	fun `test multi-version versionedManifest with action configures manifest correctly`(
		jarProvider: (Project, Project) -> TaskProvider<Jar>,
		specTitle: String,
		implTitle: String,
	) {
		testManifestConfiguration(
			jarProvider,
			{ jar ->
				jar.versionedManifest("vendor", "1.3.2", "4.2") {
					attributes(
						mapOf(
							"Name" to "dev/jaronline/gradle",
						),
					)
				}
			},
			specTitle,
			implTitle,
			"vendor",
			mapOf(
				"Name" to "dev/jaronline/gradle",
				"Specification-Version" to "1.3.2",
				"Implementation-Version" to "4.2",
			),
		)
	}

	@ParameterizedTest
	@MethodSource("manifestCases")
	fun `test single version versionedManifest without action configures manifest correctly`(
		jarProvider: (Project, Project) -> TaskProvider<Jar>,
		specTitle: String,
		implTitle: String,
	) {
		testManifestConfiguration(
			jarProvider,
			{ jar -> jar.versionedManifest("vendor", "5.1.3") },
			specTitle,
			implTitle,
			"vendor",
			mapOf(
				"Specification-Version" to "5.1.3",
				"Implementation-Version" to "5.1.3",
			),
		)
	}

	@ParameterizedTest
	@MethodSource("manifestCases")
	fun `test single version versionedManifest with action configures manifest correctly`(
		jarProvider: (Project, Project) -> TaskProvider<Jar>,
		specTitle: String,
		implTitle: String,
	) {
		testManifestConfiguration(
			jarProvider,
			{ jar ->
				jar.versionedManifest("vendor", "5.1.3") {
					attributes(
						mapOf(
							"Name" to "dev/jaronline/gradle",
						),
					)
				}
			},
			specTitle,
			implTitle,
			"vendor",
			mapOf(
				"Name" to "dev/jaronline/gradle",
				"Specification-Version" to "5.1.3",
				"Implementation-Version" to "5.1.3",
			),
		)
	}

	@ParameterizedTest
	@MethodSource("manifestCases")
	fun `test project version versionedManifest without action configures manifest correctly`(
		jarProvider: (Project, Project) -> TaskProvider<Jar>,
		specTitle: String,
		implTitle: String,
	) {
		project.version = "5.1.3"
		testManifestConfiguration(
			jarProvider,
			{ jar -> jar.versionedManifest("vendor") },
			specTitle,
			implTitle,
			"vendor",
			mapOf(
				"Specification-Version" to "5.1.3",
				"Implementation-Version" to "5.1.3",
			),
		)
	}

	@ParameterizedTest
	@MethodSource("manifestCases")
	fun `test project version versionedManifest with action configures manifest correctly`(
		jarProvider: (Project, Project) -> TaskProvider<Jar>,
		specTitle: String,
		implTitle: String,
	) {
		project.version = "5.1.3"
		testManifestConfiguration(
			jarProvider,
			{ jar ->
				jar.versionedManifest("vendor") {
					attributes(
						mapOf(
							"Name" to "dev/jaronline/gradle",
						),
					)
				}
			},
			specTitle,
			implTitle,
			"vendor",
			mapOf(
				"Name" to "dev/jaronline/gradle",
				"Specification-Version" to "5.1.3",
				"Implementation-Version" to "5.1.3",
			),
		)
	}

	@ParameterizedTest
	@MethodSource("manifestCases")
	fun `test jaronlineManifest without action configures manifest correctly`(
		jarProvider: (Project, Project) -> TaskProvider<Jar>,
		specTitle: String,
		implTitle: String,
	) {
		testManifestConfiguration(
			jarProvider,
			{ jar -> jar.jaronlineManifest() },
			specTitle,
			implTitle,
			"jaronline",
		)
	}

	@ParameterizedTest
	@MethodSource("manifestCases")
	fun `test jaronlineManifest with action configures manifest correctly`(
		jarProvider: (Project, Project) -> TaskProvider<Jar>,
		specTitle: String,
		implTitle: String,
	) {
		testManifestConfiguration(
			jarProvider,
			{ jar ->
				jar.jaronlineManifest {
					attributes(
						mapOf(
							"Name" to "dev/jaronline/gradle",
						),
					)
				}
			},
			specTitle,
			implTitle,
			"jaronline",
			mapOf(
				"Name" to "dev/jaronline/gradle",
			),
		)
	}

	@ParameterizedTest
	@MethodSource("manifestCases")
	fun `test multi-version versionedJaronlineManifest without action configures manifest correctly`(
		jarProvider: (Project, Project) -> TaskProvider<Jar>,
		specTitle: String,
		implTitle: String,
	) {
		testManifestConfiguration(
			jarProvider,
			{ jar -> jar.versionedJaronlineManifest("1.3.2", "4.2") },
			specTitle,
			implTitle,
			"jaronline",
			mapOf(
				"Specification-Version" to "1.3.2",
				"Implementation-Version" to "4.2",
			),
		)
	}

	@ParameterizedTest
	@MethodSource("manifestCases")
	fun `test multi-version versionedJaronlineManifest with action configures manifest correctly`(
		jarProvider: (Project, Project) -> TaskProvider<Jar>,
		specTitle: String,
		implTitle: String,
	) {
		testManifestConfiguration(
			jarProvider,
			{ jar ->
				jar.versionedJaronlineManifest("1.3.2", "4.2") {
					attributes(
						mapOf(
							"Name" to "dev/jaronline/gradle",
						),
					)
				}
			},
			specTitle,
			implTitle,
			"jaronline",
			mapOf(
				"Name" to "dev/jaronline/gradle",
				"Specification-Version" to "1.3.2",
				"Implementation-Version" to "4.2",
			),
		)
	}

	@ParameterizedTest
	@MethodSource("manifestCases")
	fun `test single version versionedJaronlineManifest without action configures manifest correctly`(
		jarProvider: (Project, Project) -> TaskProvider<Jar>,
		specTitle: String,
		implTitle: String,
	) {
		testManifestConfiguration(
			jarProvider,
			{ jar -> jar.versionedJaronlineManifest("5.1.3") },
			specTitle,
			implTitle,
			"jaronline",
			mapOf(
				"Specification-Version" to "5.1.3",
				"Implementation-Version" to "5.1.3",
			),
		)
	}

	@ParameterizedTest
	@MethodSource("manifestCases")
	fun `test single version versionedJaronlineManifest with action configures manifest correctly`(
		jarProvider: (Project, Project) -> TaskProvider<Jar>,
		specTitle: String,
		implTitle: String,
	) {
		testManifestConfiguration(
			jarProvider,
			{ jar ->
				jar.versionedJaronlineManifest("5.1.3") {
					attributes(
						mapOf(
							"Name" to "dev/jaronline/gradle",
						),
					)
				}
			},
			specTitle,
			implTitle,
			"jaronline",
			mapOf(
				"Name" to "dev/jaronline/gradle",
				"Specification-Version" to "5.1.3",
				"Implementation-Version" to "5.1.3",
			),
		)
	}

	@ParameterizedTest
	@MethodSource("manifestCases")
	fun `test project version versionedJaronlineManifest without action configures manifest correctly`(
		jarProvider: (Project, Project) -> TaskProvider<Jar>,
		specTitle: String,
		implTitle: String,
	) {
		project.version = "5.1.3"
		testManifestConfiguration(
			jarProvider,
			{ jar -> jar.versionedJaronlineManifest() },
			specTitle,
			implTitle,
			"jaronline",
			mapOf(
				"Specification-Version" to "5.1.3",
				"Implementation-Version" to "5.1.3",
			),
		)
	}

	@ParameterizedTest
	@MethodSource("manifestCases")
	fun `test project version versionedJaronlineManifest with action configures manifest correctly`(
		jarProvider: (Project, Project) -> TaskProvider<Jar>,
		specTitle: String,
		implTitle: String,
	) {
		project.version = "5.1.3"
		testManifestConfiguration(
			jarProvider,
			{ jar ->
				jar.versionedJaronlineManifest {
					attributes(
						mapOf(
							"Name" to "dev/jaronline/gradle",
						),
					)
				}
			},
			specTitle,
			implTitle,
			"jaronline",
			mapOf(
				"Name" to "dev/jaronline/gradle",
				"Specification-Version" to "5.1.3",
				"Implementation-Version" to "5.1.3",
			),
		)
	}

	@ParameterizedTest
	@MethodSource("jarReturnCases")
	fun `test configure manifest returns jar`(
		jarProvider: (Project, Project) -> TaskProvider<Jar>,
		configureJar: (Jar) -> Jar,
	) {
		val jar = jarProvider.invoke(project, subproject).get()

		val result = configureJar.invoke(jar)

		assertEquals(jar, result)
	}

	private fun testManifestConfiguration(
		jarProvider: (Project, Project) -> TaskProvider<Jar>,
		configureJar: (Jar) -> Jar,
		specTitle: String,
		implTitle: String,
		vendor: String,
		extraManifestAttributes: Map<String, Any> = mapOf(),
	) {
		val jar = jarProvider.invoke(project, subproject).get()

		configureJar.invoke(jar)

		assertEquals(
			mapOf<String, Any>(
				"Manifest-Version" to "1.0",
				"Specification-Title" to specTitle,
				"Specification-Vendor" to vendor,
				"Implementation-Title" to implTitle,
				"Implementation-Vendor" to vendor,
			) + extraManifestAttributes,
			jar.manifest.attributes.toMap(),
		)
	}

	companion object {
		@JvmStatic
		fun manifestCases(): Stream<Arguments> =
			Stream.of(
				*listOf("jar", "sourcesJar", "javadocJar")
					.flatMap { name ->
						listOf(
							Arguments.of(
								{ project: Project, _: Project ->
									project.tasks.named<Jar>(name)
								},
								"root-project",
								"root-project",
							),
							Arguments.of(
								{ _: Project, subproject: Project ->
									subproject.tasks.named<Jar>(name)
								},
								"subproject",
								"subproject",
							),
						)
					}.toTypedArray(),
			)

		@JvmStatic
		fun jarReturnCases(): Stream<Arguments> =
			Stream.of(
				*listOf("jar", "sourcesJar", "javadocJar")
					.flatMap { name ->
						listOf(
							name to { jar: Jar -> jar.defaultManifest("vendor") },
							name to { jar: Jar -> jar.versionedManifest("vendor", "1.0.0", "3.2") },
							name to { jar: Jar -> jar.versionedManifest("vendor", "1.0.0") },
							name to { jar: Jar -> jar.versionedManifest("vendor") },
							name to { jar: Jar -> jar.jaronlineManifest() },
							name to { jar: Jar -> jar.versionedJaronlineManifest("1.0.0", "3.2") },
							name to { jar: Jar -> jar.versionedJaronlineManifest("1.0.0") },
							name to { jar: Jar -> jar.versionedJaronlineManifest() },
						)
					}.flatMap { (name, configureJar) ->
						listOf(
							Arguments.of(
								{ project: Project, _: Project ->
									project.tasks.named<Jar>(name)
								},
								configureJar,
							),
							Arguments.of(
								{ _: Project, subproject: Project ->
									subproject.tasks.named<Jar>(name)
								},
								configureJar,
							),
						)
					}.toTypedArray(),
			)
	}
}
