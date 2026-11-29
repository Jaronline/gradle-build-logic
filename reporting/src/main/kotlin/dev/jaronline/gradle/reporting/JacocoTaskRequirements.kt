package dev.jaronline.gradle.reporting

import org.gradle.api.GradleException
import org.gradle.api.Project
import org.gradle.api.tasks.SourceSetContainer
import org.gradle.kotlin.dsl.findByType

internal fun Project.checkRequirements(method: String) {
	if (!pluginManager.hasPlugin("jacoco")) {
		throw GradleException("$method can only be used with the jacoco plugin enabled!")
	}
	if (extensions.findByType<SourceSetContainer>() == null) {
		throw GradleException("$method can only be used with the sourceSets extension!")
	}
}
