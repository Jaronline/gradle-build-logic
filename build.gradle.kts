import com.diffplug.gradle.spotless.KotlinExtension
import dev.jaronline.gradle.formatting.baseJaronlineRules
import dev.jaronline.gradle.kotlin.kotlin
import dev.jaronline.gradle.project.blameJared
import dev.jaronline.gradle.project.changelog.defaultReleaseNotesFile
import dev.jaronline.gradle.project.changelog.monorepoVersionPrefix
import dev.jaronline.gradle.project.changelog.semverIntroduction
import dev.jaronline.gradle.project.githubPackages
import dev.jaronline.gradle.project.jaronline
import dev.jaronline.gradle.project.versionedJaronlineManifest
import dev.jaronline.gradle.publish.gitScm
import dev.jaronline.gradle.publish.jaronlineDeveloper
import dev.jaronline.gradle.publish.mitLicense
import dev.jaronline.gradle.reporting.jacocoReportTask
import dev.jaronline.gradle.test.defaultTestLogging
import dev.jaronline.gradle.test.junitJupiter
import dev.jaronline.gradle.test.junitPlatform

plugins {
	id("dev.jaronline.build-properties")
	alias(libs.plugins.jaronline.project)
	alias(libs.plugins.jaronline.changelog)
	alias(libs.plugins.jaronline.subproject.dependencies)
	alias(libs.plugins.jaronline.readme.template)
	alias(libs.plugins.jaronline.formatting)
	alias(libs.plugins.jaronline.jacoco.aggregation)
	`kotlin-dsl`
	alias(libs.plugins.dokka)
	alias(libs.plugins.maven.publish)
	alias(libs.plugins.sonar)
	alias(libs.plugins.jaronline.mockito) apply false
}

if (buildProperties.projectVersion.isPresent) {
	spotlessChangelog.forceNextVersion(buildProperties.projectVersion.get())
}

group = buildProperties.groupId.get()
version = spotlessChangelog.versionNext

subprojects.forEach {
	project.evaluationDependsOn(it.path)
}

testing {
	@Suppress("UnstableApiUsage")
	suites {
		val smokeTest =
			register<JvmTestSuite>("smokeTest") {
				dependencies {
					implementation(junitJupiter("params", libs.versions.junit.get()))
				}

				targets {
					all {
						testTask.configure {
							val jarFileProvider = tasks.jar.flatMap { it.archiveFile }
							val externalClasspath =
								configurations.named("runtimeClasspath").map { cfg ->
									cfg.files -
										sourceSets.main
											.get()
											.output.files
								}

							dependsOn(tasks.jar, tasks.publishToMavenLocal)
							inputs.files(jarFileProvider, externalClasspath)

							systemProperty("publishedPluginVersion", project.version.toString())

							doFirst {
								val classpathFiles =
									buildList {
										add(jarFileProvider.get().asFile)
										addAll(externalClasspath.get())
									}
								systemProperty(
									"pluginClasspath",
									classpathFiles.joinToString(File.pathSeparator) { it.absolutePath },
								)
							}
						}
					}
				}
			}

		named<JvmTestSuite>("test") {
			targets {
				all {
					testTask.configure {
						shouldRunAfter(smokeTest)
					}
				}
			}
		}
	}
}

jacoco.aggregation {
	testSuites("test", "integrationTest")
}

sonar {
	properties {
		property("sonar.projectKey", "Jaronline_gradle-build-logic")
		property("sonar.organization", "jaronline")
	}
}

sourceSets {
	main {
		kotlin.setSrcDirs(listOf<String>())
	}
	test {
		kotlin.setSrcDirs(listOf<String>())
		resources.setSrcDirs(listOf<String>())
	}
	configureEach {
		java.setSrcDirs(listOf<String>())
	}
}

val smokeTest =
	sourceSets.named("smokeTest") {
		resources.setSrcDirs(listOf<String>())
	}

dependencies {
	subprojects.forEach {
		dependencyClasses(project(it.path)) {
			isTransitive = false
		}
		dependencyResources(project(it.path)) {
			isTransitive = false
		}
		dependencySources(project(it.path)) {
			isTransitive = false
		}
		jacocoAggregation(project(it.path))
		dokka(project(it.path))
	}
	api(libs.plugin.spotless)
	api(libs.plugin.java.formatting)
	api(kotlin("gradle-plugin", libs.versions.kotlin.get()))
	api(libs.plugin.dokka)
	api(libs.plugin.changelog)
	api(libs.plugin.spotless.changelog)
}

gradlePlugin {
	testSourceSets(smokeTest.get())
}

java {
	withSourcesJar()
	withJavadocJar()
}

tasks.jar {
	duplicatesStrategy = DuplicatesStrategy.EXCLUDE
}

tasks.processResources {
	duplicatesStrategy = DuplicatesStrategy.EXCLUDE
}

val sourcesJar =
	tasks.named<Jar>("sourcesJar") {
		exclude("**/Readme.md")
		duplicatesStrategy = DuplicatesStrategy.EXCLUDE
		archiveClassifier.set("sources")
	}

val javadocJar =
	tasks.named<Jar>("javadocJar") {
		from(tasks.named("dokkaGeneratePublicationHtml"))
		duplicatesStrategy = DuplicatesStrategy.EXCLUDE
		archiveClassifier.set("javadoc")
	}

spotless {
	ratchetFrom = "origin/main"

	kotlinGradle {
		target(
			"*.gradle.kts",
			"build-logic/*.gradle.kts",
			*subprojects.map { "${it.projectDir.path}/*.gradle.kts" }.toTypedArray(),
		)
		baseJaronlineRules()
	}

	kotlin {
		target("*/src/*/kotlin/dev/jaronline/**/*.kt")
		baseJaronlineRules()
		forbidRegex(
			"illegalKotlinInternalImport",
			"""^\s*import\s+kotlin\.internal""",
			"Illegal import 'kotlin.internal'",
		)
		forbidRegex(
			"illegalGradleInternalImport",
			"""^\s*import\s+org\.gradle\.internal""",
			"Illegal import 'org.gradle.internal'",
		)
	}

	format("kotlinMain", KotlinExtension::class.java) {
		target("*/src/main/kotlin/dev/jaronline/**/*.kt")
		forbidRegex(
			"illegalGradleApiInternalImport",
			"""^\s*import\s+org\.gradle\.api\.internal""",
			"Illegal import 'org.gradle.api.internal'",
		)
	}
}

repositories {
	exclusiveContent {
		forRepository { blameJared() }
		filter {
			includeGroup("net.mezzdev.java-formatting")
			includeModule("net.mezzdev.gradle", "JavaFormatting")
		}
	}
	mavenCentral()
	gradlePluginPortal()
}

publishing {
	repositories {
		jaronline("releases") {
			credentials(PasswordCredentials::class.java)
		}

		githubPackages("Jaronline", "gradle-build-logic") {
			credentials {
				username = buildProperties.githubActor
				password = buildProperties.githubToken
			}
		}
	}
}

mavenPublishing {
	signAllPublications()
	publishToMavenCentral()
	coordinates(group.toString(), base.archivesName.get(), version.toString())

	pom {
		name = buildProperties.projectName
		description = buildProperties.projectDescription
		inceptionYear = buildProperties.projectInceptionYear
		url = buildProperties.githubUrl.map { "https://$it/" }
		licenses {
			mitLicense {
				distribution = "repo"
			}
		}
		developers {
			jaronlineDeveloper()
		}
		gitScm(buildProperties.githubUrl)
	}
}

afterEvaluate {
	publishing {
		publications {
			named<MavenPublication>("pluginMaven") {
				setArtifacts(listOf<Any>())
				artifact(tasks.jar)
				artifact(sourcesJar)
				artifact(javadocJar)
			}
		}
	}
}

allprojects {
	dependencyLocking {
		lockAllConfigurations()
	}

	tasks.withType<Jar>().configureEach {
		versionedJaronlineManifest()
	}

	tasks.withType<JavaCompile>().configureEach {
		options.release.set(JavaVersion.toVersion(libs.versions.java.get()).majorVersion.toInt())
	}

	plugins.withId("kotlin-dsl") {
		kotlin {
			jvmToolchain(JavaLanguageVersion.of(libs.versions.java.get()).asInt())
		}
	}

	plugins.withId("dev.jaronline.project") {
		idea {
			module {
				isDownloadSources = true
				isDownloadJavadoc = false
			}
		}

		eclipse {
			classpath {
				isDownloadSources = true
				isDownloadJavadoc = false
			}
		}
	}

	plugins.withId("jvm-test-suite") {
		testing {
			suites {
				@Suppress("UnstableApiUsage")
				withType<JvmTestSuite>().configureEach {
					targets {
						all {
							testTask.configure {
								useJUnitPlatform()
								defaultTestLogging()
							}
						}
					}

					dependencies {
						implementation(junitJupiter("api", libs.versions.junit.get()))
						implementation(kotlin("test", libs.versions.kotlin.get()))
						runtimeOnly(junitJupiter("engine"))
						runtimeOnly(junitPlatform("launcher"))
					}
				}
			}
		}
	}

	plugins.withId("jacoco") {
		val jacoco = the<JacocoPluginExtension>()

		val jacocoTestReport =
			tasks.named<JacocoReport>("jacocoTestReport") {
				dependsOn(tasks.test)
			}

		tasks.test {
			finalizedBy(jacocoTestReport)
		}

		tasks.withType<JacocoReport>().configureEach {
			reports {
				xml.required = true

				if (name == "jacocoIntegrationTestReport") {
					xml.outputLocation = file("${jacoco.reportsDirectory.get()}/integrationTest/$name.xml")
				}
			}
		}
	}

	plugins.withId("java-gradle-plugin") {
		gradlePlugin {
			if (path != ":") {
				isAutomatedPublishing = false
			}

			plugins {
				mapOf<String, Runnable>(
					":formatting" to
						Runnable {
							register("formatting") {
								id = "dev.jaronline.formatting"
								implementationClass = "dev.jaronline.gradle.formatting.FormattingPlugin"
							}
						},
					":kotlin" to
						Runnable {
							register("kotlin") {
								id = "dev.jaronline.project.kotlin"
								implementationClass = "dev.jaronline.gradle.kotlin.KotlinPlugin"
							}
						},
					":project" to
						Runnable {
							register("subprojectDependencies") {
								id = "dev.jaronline.project.subproject-dependencies"
								implementationClass = "dev.jaronline.gradle.project.SubprojectDependenciesPlugin"
							}
							register("readmeTemplate") {
								id = "dev.jaronline.project.readme-template"
								implementationClass = "dev.jaronline.gradle.project.readme.ReadmeTemplatePlugin"
							}
							register("changelog") {
								id = "dev.jaronline.project.changelog"
								implementationClass = "dev.jaronline.gradle.project.changelog.ChangelogPlugin"
							}
							register("project") {
								id = "dev.jaronline.project"
								implementationClass = "dev.jaronline.gradle.project.ProjectPlugin"
							}
						},
					":reporting" to
						Runnable {
							register("jacocoAggregation") {
								id = "dev.jaronline.reporting.jacoco.aggregation"
								implementationClass =
									"dev.jaronline.gradle.reporting.aggregation.JacocoAggregationPlugin"
							}
						},
					":testing" to
						Runnable {
							register("mockito") {
								id = "dev.jaronline.test.mockito"
								implementationClass = "dev.jaronline.gradle.test.mockito.MockitoPlugin"
							}
						},
				).filter { listOf(":", it.key).contains(path) }.values.forEach(Runnable::run)
			}
		}
	}
}

tasks.named<Test>("smokeTest") {
	systemProperty("pluginIds", gradlePlugin.plugins.joinToString(File.pathSeparator) { it.id })
}

jacocoReportTask(
	"codeCoverageReport",
	*subprojects
		.flatMap { project ->
			project.tasks.withType<Test>().named { it in listOf("test", "integrationTest") }
		}.toTypedArray(),
).configure {
	sourceSets(*subprojects.map { project -> project.sourceSets.main.get() }.toTypedArray())

	reports {
		xml.required = true
	}
}

readmeTemplate {
	properties =
		mapOf(
			"version" to spotlessChangelog.versionLast,
			"pluginsList" to gradlePlugin.plugins.sortedBy { it.id }.joinToString("\n") { "- `${it.id}`" },
		)
}

changelog {
	monorepoVersionPrefix(project)
	semverIntroduction()
	defaultReleaseNotesFile()
	repositoryUrl.set("https://${buildProperties.githubUrl.get()}")
}
