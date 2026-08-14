plugins {
    id("skrape.convention.kotlin-jvm")
    id("skrape.convention.publish-jvm")
    id("skrape.convention.kover")
}

dependencies {
    api(projects.fetcher.baseFetcher)
    api(libs.htmlunit) {
        exclude("org.eclipse.jetty.websocket") // avoid android crash; see #93
    }
    api(libs.logback.classic)
    api(libs.log4j.over.slf4j)

    testImplementation(projects.testUtils)
}
