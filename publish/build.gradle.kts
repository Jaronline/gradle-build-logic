import dev.jaronline.gradle.test.junitJupiter

plugins {
	id("dev.jaronline.build-properties")
	alias(libs.plugins.jaronline.project)
	`kotlin-dsl`
	id("org.jetbrains.dokka")
	id("jacoco")
}

group = "${buildProperties.groupId.get()}.publish"

repositories {
	gradlePluginPortal()
}

dependencies {
	testImplementation(junitJupiter("params", libs.versions.junit.get()))
}

sourceSets {
	configureEach {
		java.setSrcDirs(listOf<String>())
		resources.setSrcDirs(listOf<String>())
	}
}

java {
	withSourcesJar()
	withJavadocJar()
}

tasks.named<Jar>("javadocJar") {
	from(tasks.dokkaGeneratePublicationHtml.flatMap { it.outputDirectory })
	archiveClassifier.set("javadoc")
}