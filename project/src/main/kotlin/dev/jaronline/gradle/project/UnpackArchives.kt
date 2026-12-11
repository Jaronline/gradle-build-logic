// https://github.com/mezz/JustEnoughItems/blob/26.3/buildSrc/src/main/kotlin/mezz/jei/gradle/UnpackArchives.kt
package dev.jaronline.gradle.project

import org.gradle.api.DefaultTask
import org.gradle.api.file.ArchiveOperations
import org.gradle.api.file.ConfigurableFileCollection
import org.gradle.api.file.DirectoryProperty
import org.gradle.api.file.DuplicatesStrategy
import org.gradle.api.file.FileSystemOperations
import org.gradle.api.provider.SetProperty
import org.gradle.api.tasks.Input
import org.gradle.api.tasks.InputFiles
import org.gradle.api.tasks.OutputDirectory
import org.gradle.api.tasks.PathSensitive
import org.gradle.api.tasks.PathSensitivity
import org.gradle.api.tasks.TaskAction
import javax.inject.Inject

/**
 * A task that unpacks JAR archives into a directory.
 *
 * [original source](https://github.com/mezz/JustEnoughItems/blob/26.3/buildSrc/src/main/kotlin/mezz/jei/gradle/UnpackArchives.kt)
 *
 * @author Mezz
 * @since 0.6.0
 */
abstract class UnpackArchives : DefaultTask() {
	/**
	 * File patterns to exclude from being unpacked.
	 *
	 * [original source](https://github.com/mezz/JustEnoughItems/blob/26.3/buildSrc/src/main/kotlin/mezz/jei/gradle/UnpackArchives.kt#L19-L20)
	 *
	 * @author Mezz
	 * @since 0.6.0
	 */
	@get:Input
	abstract val excludedPatterns: SetProperty<String>

	/**
	 * Collection of the JAR archives to unpack.
	 *
	 * [original source](https://github.com/mezz/JustEnoughItems/blob/26.3/buildSrc/src/main/kotlin/mezz/jei/gradle/UnpackArchives.kt#L22-L24)
	 *
	 * @author Mezz
	 * @since 0.6.0
	 */
	@get:InputFiles
	@get:PathSensitive(PathSensitivity.RELATIVE)
	abstract val archives: ConfigurableFileCollection

	/**
	 * The directory to unpack the JAR archives to.
	 *
	 * [original source](https://github.com/mezz/JustEnoughItems/blob/26.3/buildSrc/src/main/kotlin/mezz/jei/gradle/UnpackArchives.kt#L26-L27)
	 *
	 * @author Mezz
	 * @since 0.6.0
	 */
	@get:OutputDirectory
	abstract val outputDirectory: DirectoryProperty

	@get:Inject
	abstract val archiveOperations: ArchiveOperations

	@get:Inject
	abstract val fileSystemOperations: FileSystemOperations

	init {
		excludedPatterns.convention(emptySet())
	}

	@TaskAction
	fun unpack() {
		fileSystemOperations.sync {
			from(archives.map(archiveOperations::zipTree))
			into(outputDirectory)
			exclude(excludedPatterns.get())
			duplicatesStrategy = DuplicatesStrategy.EXCLUDE
		}
	}
}
