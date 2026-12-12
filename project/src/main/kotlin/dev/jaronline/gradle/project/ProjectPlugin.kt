package dev.jaronline.gradle.project

import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.plugins.JavaPlugin
import org.gradle.api.tasks.bundling.AbstractArchiveTask
import org.gradle.api.tasks.compile.JavaCompile
import org.gradle.api.tasks.javadoc.Javadoc
import org.gradle.external.javadoc.StandardJavadocDocletOptions
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.withType
import org.gradle.plugins.ide.eclipse.EclipsePlugin
import org.gradle.plugins.ide.idea.IdeaPlugin
import org.gradle.plugins.ide.idea.model.IdeaModel

/**
 * @author JaronZ
 * @since 1.0.0
 */
class ProjectPlugin : Plugin<Project> {
	override fun apply(project: Project): Unit =
		project.run {
			pluginManager.apply(JavaPlugin::class.java)
			pluginManager.apply(IdeaPlugin::class.java)
			pluginManager.apply(EclipsePlugin::class.java)

			extensions.configure<IdeaModel> {
				module {
					excludeDirs.addAll(files("build", "out", "logs"))
				}
			}

			tasks.withType<Javadoc>().configureEach {
				// workaround cast for https://github.com/gradle/gradle/issues/7038
				val standardJavadocDocletOptions = options as StandardJavadocDocletOptions
				// prevent java 8's strict doclint for javadocs from failing builds
				standardJavadocDocletOptions.addStringOption("Xdoclint:none", "-quiet")
				// Omit bundled web fonts to reduce the size of the generated documentation.
				standardJavadocDocletOptions.addBooleanOption("-no-fonts", true)
			}

			tasks.withType<JavaCompile>().configureEach {
				options.encoding = "UTF-8"
				options.isDeprecation = true
				options.compilerArgs.add("-Xlint:unchecked")
			}

			// Activate reproducible builds
			// https://docs.gradle.org/current/userguide/working_with_files.html#sec:reproducible_archives
			tasks.withType<AbstractArchiveTask>().configureEach {
				isPreserveFileTimestamps = false
				isReproducibleFileOrder = true
			}
		}
}
