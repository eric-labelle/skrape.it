plugins {
    buildsrc.convention.`kotlin-jvm`
    buildsrc.convention.kover
}

dependencies {
    compileOnly(projects.htmlParser)

    api(libs.wiremock)

    implementation(libs.testcontainers)
    implementation(libs.testcontainers.junit)

    testImplementation(libs.rest.assured.kotlin)
}
