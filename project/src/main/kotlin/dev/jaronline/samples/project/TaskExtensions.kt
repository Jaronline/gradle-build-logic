package dev.jaronline.samples.project

import dev.jaronline.gradle.project.defaultManifest
import dev.jaronline.gradle.project.versionedJaronlineManifest
import dev.jaronline.gradle.project.versionedManifest
import org.gradle.jvm.tasks.Jar

private fun Jar.defaultManifestSample() {
	defaultManifest("MyCompany")
}

private fun Jar.multiVersionVersionedManifestSample() {
	versionedManifest("MyCompany", "1.6.3", "6.2.1")
}

private fun Jar.singleVersionVersionedManifestSample() {
	versionedManifest("MyCompany", "1.6.3")
}

private fun Jar.projectVersionVersionedManifestSample() {
	versionedManifest("MyCompany")
}

private fun Jar.multiVersionVersionedJaronlineManifestSample() {
	versionedJaronlineManifest("1.6.3", "6.2.1")
}

private fun Jar.singleVersionVersionedJaronlineManifestSample() {
	versionedJaronlineManifest("1.6.3")
}
