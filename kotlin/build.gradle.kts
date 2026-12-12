plugins {
	id("dev.jaronline.build-properties")
	alias(libs.plugins.jaronline.project)
	`kotlin-dsl`
	id("org.jetbrains.dokka")
	id("jacoco")
}

group = "${buildProperties.groupId.get()}.kotlin"

repositories {
	gradlePluginPortal()
}

dependencies {
	implementation(kotlin("gradle-plugin", libs.versions.kotlin.get()))
	implementation(libs.plugin.dokka)
	testImplementation(gradleApi())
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