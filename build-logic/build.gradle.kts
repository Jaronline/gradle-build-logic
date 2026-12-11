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
		forRepository { maven("https://maven.jaronline.dev/releases/") }
		filter {
			@Suppress("UnstableApiUsage")
			includeGroupAndSubgroups("dev.jaronline.gradle")
		}
	}
	gradlePluginPortal()
}

dependencies {
	implementation(libs.jaronline.build.logic)
}

gradlePlugin {
	plugins {
		register("buildProperties") {
			id = "dev.jaronline.build-properties"
			implementationClass = "dev.jaronline.gradle.BuildPropertiesPlugin"
		}
		register("project") {
			id = "dev.jaronline.project"
			implementationClass = "dev.jaronline.gradle.ProjectPlugin"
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
