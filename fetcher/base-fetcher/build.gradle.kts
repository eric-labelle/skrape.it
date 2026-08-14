@file:Suppress("PropertyName")

plugins {
    id("skrape.convention.kotlin-jvm")
    id("skrape.convention.publish-jvm")
    id("skrape.convention.kover")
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
