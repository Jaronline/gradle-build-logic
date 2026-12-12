import dev.jaronline.gradle.reporting.jacocoReportTask
import dev.jaronline.gradle.test.junitJupiter
import dev.jaronline.gradle.test.mockito.useMockitoAgent

plugins {
	id("dev.jaronline.build-properties")
    alias(libs.plugins.jaronline.project)
    `kotlin-dsl`
    id("org.jetbrains.dokka")
    alias(libs.plugins.jaronline.mockito)
    id("jacoco")
}

group = "${buildProperties.groupId.get()}.project"

repositories {
    gradlePluginPortal()
}

dependencies {
    implementation(libs.plugin.changelog)
	implementation(libs.plugin.spotless.changelog)
}

testing {
    @Suppress("UnstableApiUsage")
    suites {
        val test =
            named<JvmTestSuite>("test") {
                dependencies {
                    implementation(junitJupiter("params"))
                    implementation(mockito.library("junit-jupiter").get())
                }

                targets {
                    all {
                        testTask.configure {
                            useMockitoAgent()
                        }
                    }
                }
            }

        val integrationTest =
            register<JvmTestSuite>("integrationTest") {
                dependencies {
                    implementation(project())
                    implementation(gradleApi())
                }

                targets {
                    all {
                        testTask.configure {
                            shouldRunAfter(test)
                        }

                        jacocoReportTask(testTask)
                    }
                }
            }

        register<JvmTestSuite>("functionalTest") {
            targets {
                all {
                    testTask.configure {
                        shouldRunAfter(integrationTest)
                    }
                }
            }
        }
    }
}

jacocoReportTask("codeCoverageReport", tasks.test, tasks.named<Test>("integrationTest"))

sourceSets {
    named("main") {
        resources.setSrcDirs(listOf<String>())
    }
    named("test") {
        resources.setSrcDirs(listOf<String>())
    }
    named("integrationTest") {
        resources.setSrcDirs(listOf<String>())
    }
    configureEach {
        java.setSrcDirs(listOf<String>())
    }
}

gradlePlugin {
    testSourceSets(sourceSets.named("functionalTest").get())
}

java {
    withSourcesJar()
    withJavadocJar()
}

tasks.named<Jar>("javadocJar") {
    from(tasks.dokkaGeneratePublicationHtml.flatMap { it.outputDirectory })
    archiveClassifier.set("javadoc")
}
