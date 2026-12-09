plugins {
	`kotlin-dsl`
}

repositories {
	exclusiveContent {
		forRepository { maven("https://maven.blamejared.com/") }
		filter {
			includeGroup("net.mezzdev.java-formatting")
			includeModule("net.mezzdev.gradle", "JavaFormatting")
		}
	}
	exclusiveContent {
		forRepositories(
			maven("https://maven.jaronline.dev/releases/"),
			// Fallback repository for Jaronline gradle-build-logic plugins
			maven("https://maven.pkg.github.com/Jaronline/gradle-build-logic") {
				credentials {
					username = providers.environmentVariable("GITHUB_ACTOR").orNull
					password = providers.environmentVariable("GITHUB_TOKEN").orNull
				}
			},
		)
		filter {
			@Suppress("UnstableApiUsage")
			includeGroupAndSubgroups("dev.jaronline.gradle")
		}
	}
	gradlePluginPortal()
}

dependencies {
	implementation(libs.jaronline.build.logic)
	implementation(libs.plugin.changelog)
	implementation(libs.plugin.spotless.changelog)
}

gradlePlugin {
	plugins {
		register("buildProperties") {
			id = "dev.jaronline.build-properties"
			implementationClass = "dev.jaronline.gradle.build.BuildPropertiesPlugin"
		}
		register("changelog") {
			id = "dev.jaronline.changelog"
			implementationClass = "dev.jaronline.gradle.project.ChangelogPlugin"
		}
		register("project") {
			id = "dev.jaronline.project"
			implementationClass = "dev.jaronline.gradle.project.ProjectPlugin"
		}
		register("jar") {
			id = "dev.jaronline.jar"
			implementationClass = "dev.jaronline.gradle.project.JarPlugin"
		}
		register("jacoco") {
			id = "dev.jaronline.report.jacoco"
			implementationClass = "dev.jaronline.gradle.test.JacocoReportPlugin"
		}
	}
}

sourceSets {
	named("main") {
		java.setSrcDirs(listOf<String>())
		resources.setSrcDirs(listOf<String>())
	}
	named("test") {
		java.setSrcDirs(listOf<String>())
		kotlin.setSrcDirs(listOf<String>())
		resources.setSrcDirs(listOf<String>())
	}
}
