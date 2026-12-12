package dev.jaronline.samples.reporting

import dev.jaronline.gradle.reporting.jacocoCoverageVerificationTask
import org.gradle.api.Project
import org.gradle.api.tasks.testing.Test
import org.gradle.kotlin.dsl.named
import org.gradle.kotlin.dsl.withType

private fun Project.jacocoCoverageVerificationTaskProviderSample() {
	jacocoCoverageVerificationTask(tasks.named<Test>("test"))
}

private fun Project.jacocoCoverageVerificationTaskTestSample() {
	jacocoCoverageVerificationTask(tasks.named<Test>("test").get())
}

private fun Project.jacocoCoverageVerificationTaskCollectionSample() {
	jacocoCoverageVerificationTask("codeCoverageVerification", tasks.withType<Test>())
}

private fun Project.jacocoCoverageVerificationTaskVarargProviderSample() {
	jacocoCoverageVerificationTask("codeCoverageVerification", tasks.named<Test>("test"), tasks.named<Test>("integrationTest"))
}

private fun Project.jacocoCoverageVerificationTaskVarargTestSample() {
	jacocoCoverageVerificationTask("codeCoverageVerification", tasks.named<Test>("test").get(), tasks.named<Test>("integrationTest").get())
}
