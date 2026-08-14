@file:Suppress("PropertyName")

plugins {
    buildsrc.convention.`kotlin-jvm`
    buildsrc.convention.`publish-jvm`
    buildsrc.convention.kover
}

dependencies {
    implementation(projects.dsl)
    implementation(libs.kotlin.reflect) {
        because("to support Result#extractIt by creating instance of a class")
    }
    api(libs.kotlinx.coroutines.jdk8)

    testImplementation(projects.testUtils)
    testImplementation(libs.ktor.client.core)
    testImplementation(libs.ktor.client.apache)
}
