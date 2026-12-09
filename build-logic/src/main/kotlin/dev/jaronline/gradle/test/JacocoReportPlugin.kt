package dev.jaronline.gradle.test

import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.tasks.testing.Test
import org.gradle.kotlin.dsl.named
import org.gradle.testing.jacoco.plugins.JacocoPlugin
import org.gradle.testing.jacoco.tasks.JacocoReport

class JacocoReportPlugin : Plugin<Project> {
	override fun apply(project: Project): Unit =
		project.run {
			pluginManager.apply(JacocoPlugin::class.java)

			val test =
				tasks.named<Test>("test") {
					finalizedBy(tasks.named("jacocoTestReport"))
				}

			tasks.named<JacocoReport>("jacocoTestReport") {
				dependsOn(test)
			}
		}
}
