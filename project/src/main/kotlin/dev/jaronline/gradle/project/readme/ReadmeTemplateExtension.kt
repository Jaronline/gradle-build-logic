package dev.jaronline.gradle.project.readme

import org.gradle.api.provider.MapProperty

/**
 * @author JaronZ
 * @since 0.7.0
 */
abstract class ReadmeTemplateExtension {
	/**
	 * The properties to use when generating the README file.
	 *
	 * @author JaronZ
	 * @since 0.7.0
	 */
	abstract val properties: MapProperty<String, Any>
}
