plugins {
    id("org.gradle.toolchains.foojay-resolver-convention")
}

rootProject.name = "buildSrc"

apply(from = "./repositories.settings.gradle.kts")
