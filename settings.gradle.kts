pluginManagement {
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
				includeGroupAndSubgroups("dev.jaronline")
			}
		}
		gradlePluginPortal()
	}
	includeBuild("build-logic")
}

plugins {
	id("org.gradle.toolchains.foojay-resolver-convention") version ("1.0.0")
}

runCatching {
	logger.info("Configuring git hooks")

	providers
		.exec {
			commandLine("git", "config", "--local", "core.hooksPath", ".githooks")
		}.result
		.get()

	logger.info("Git hooks configured")
}.onFailure {
	logger.error("Could not auto-configure Git hooks: ${it.message}")
}

rootProject.name = "gradle-build-logic"
include(
	"kotlin",
	"formatting",
	"publish",
	"project",
	"reporting",
	"testing",
)
