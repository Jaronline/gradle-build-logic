package dev.jaronline.samples.publish

import dev.jaronline.gradle.publish.gitScm
import org.gradle.api.Project
import org.gradle.api.publish.maven.MavenPom

private lateinit var project: Project

private fun MavenPom.gitScmSample() {
	gitScm(project.provider { "Jaronline/gradle-build-logic" })
}
