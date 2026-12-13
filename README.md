<div align="center">

# Gradle Build Logic

**Gradle composite build logic used across multiple Jaronline projects.**

[![GitHub](https://img.shields.io/github/license/jaronline/gradle-build-logic)](https://github.com/jaronline/gradle-build-logic/blob/main/LICENSE)
[![Quality gate status](https://sonarcloud.io/api/project_badges/measure?project=Jaronline_gradle-build-logic&metric=alert_status)](https://sonarcloud.io/summary/new_code?id=Jaronline_gradle-build-logic)

[![Maven Central Version](https://img.shields.io/maven-central/v/dev.jaronline.gradle/gradle-build-logic)](https://central.sonatype.com/artifact/dev.jaronline.gradle/gradle-build-logic)
[![Jaronline Maven Version](https://img.shields.io/maven-metadata/v?metadataUrl=https%3A%2F%2Fmaven.jaronline.dev%2Freleases%2Fdev%2Fjaronline%2Fgradle%2Fgradle-build-logic%2Fmaven-metadata.xml&strategy=highestVersion&label=jaronline%20maven)](https://maven.jaronline.dev/#/releases/dev/jaronline/gradle/gradle-build-logic)

</div>

## Usage

Add the Maven repositories to plugin resolution:

```kotlin
// settings.gradle.kts
pluginManagement {
    repositories {
        mavenCentral()
        // Fallback for jaronline packages
        maven("https://maven.jaronline.dev/releases/")
    }
}
```

Then apply one or more of the plugins to your project:

```kotlin
// build.gradle.kts
plugins {
    id("dev.jaronline.<plugin>") version "1.0.0"
}
```

## Plugins

- `dev.jaronline.formatting`
- `dev.jaronline.project`
- `dev.jaronline.project.changelog`
- `dev.jaronline.project.kotlin`
- `dev.jaronline.project.readme-template`
- `dev.jaronline.project.subproject-dependencies`
- `dev.jaronline.reporting.jacoco.aggregation`
- `dev.jaronline.test.mockito`
