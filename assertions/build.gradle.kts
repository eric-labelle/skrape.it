plugins {
    id("skrape.convention.kotlin-jvm")
    id("skrape.convention.publish-jvm")
    id("skrape.convention.kover")
}

dependencies {
    api(projects.htmlParser)
    api(projects.dsl)
    api(projects.fetcher.baseFetcher)
}
