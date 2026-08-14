package skrape.convention

plugins {
    kotlin("multiplatform")
    id("org.jetbrains.dokka")

    id("skrape.convention.base")
    id("skrape.convention.detekt")
}
