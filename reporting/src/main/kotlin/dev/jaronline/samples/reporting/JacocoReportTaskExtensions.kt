package dev.jaronline.samples.reporting

import dev.jaronline.gradle.reporting.jacocoReportTask
import org.gradle.api.Project
import org.gradle.api.tasks.testing.Test
import org.gradle.kotlin.dsl.named
import org.gradle.kotlin.dsl.withType

private fun Project.jacocoReportTaskProviderSample() {
	jacocoReportTask(tasks.named<Test>("test"))
}

private fun Project.jacocoReportTaskTestSample() {
	jacocoReportTask(tasks.named<Test>("test").get())
}

private fun Project.jacocoReportTaskCollectionSample() {
	jacocoReportTask("codeCoverageReport", tasks.withType<Test>())
}

private fun Project.jacocoReportTaskVarargProviderSample() {
	jacocoReportTask("codeCoverageReport", tasks.named<Test>("test"), tasks.named<Test>("integrationTest"))
}

private fun Project.jacocoReportTaskVarargTestSample() {
	jacocoReportTask("codeCoverageReport", tasks.named<Test>("test").get(), tasks.named<Test>("integrationTest").get())
}
