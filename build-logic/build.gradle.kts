plugins {
    `kotlin-dsl`
}

group = "it.skrape.buildlogic"

dependencies {
    implementation(libs.kotlin.gradle.plugin)
    implementation(libs.kotlin.serialization.plugin)
    implementation(libs.kotlin.reflect)

    implementation(libs.detekt.gradle.plugin)
    implementation(libs.nexus.publish.plugin)
    implementation(libs.test.logger.plugin)
    implementation(libs.gradle.versions.plugin)
    implementation(libs.dokka.gradle.plugin)
    implementation(libs.kover.gradle.plugin)
    implementation(libs.use.latest.versions.plugin)
}

kotlin {
    jvmToolchain(17)
}
