package dev.jaronline.gradle.test.mockito

import org.gradle.api.GradleException
import org.gradle.api.tasks.testing.Test
import org.gradle.kotlin.dsl.newInstance

/**
 * Configures the [Mockito](https://site.mockito.org) agent to be used.
 *
 * @receiver The Test task to configure the [Mockito](https://site.mockito.org) agent in
 * @throws GradleException when the [dev.jaronline.test.mockito][MockitoPlugin] is not applied in the project
 *
 * @author JaronZ
 * @since 0.11.0
 */
fun Test.useMockitoAgent() {
	if (!project.pluginManager.hasPlugin("dev.jaronline.test.mockito")) {
		throw GradleException("useMockitoAgent() can only be used when the dev.jaronline.test.mockito plugin has been applied!")
	}
	val agentConfiguration = project.configurations.named("mockitoAgent")
	jvmArgumentProviders.add(
		project.objects.newInstance<MockitoAgentProvider>().apply {
			agentJar.from(agentConfiguration)
		},
	)
}
