pluginManagement {
    repositories {
        gradlePluginPortal()
        mavenCentral()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.PREFER_SETTINGS)
    repositories {
        mavenCentral()
        gradlePluginPortal()
        maven("https://oss.sonatype.org/content/repositories/snapshots/") {
            mavenContent { snapshotsOnly() }
        }
    }
}

rootProject.name = "skrapeit"

includeBuild("build-logic")

include(
    ":assertions",
    ":dsl",
    ":examples:scraping",
    ":examples:use-pre-release-version",
    ":fetcher:base-fetcher",
    ":fetcher:http-fetcher",
    ":fetcher:async-fetcher",
    ":fetcher:browser-fetcher",
    ":html-parser",
    ":integrationtests",
    ":ktor-extension",
    ":mock-mvc-extension",
    ":test-utils"
)

enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version ("1.0.0")
}

// Gradle Plugin versions are defined in ./build-logic/build.gradle.kts
