plugins {
    id("skrape.convention.kotlin-jvm")
    id("skrape.convention.publish-jvm")
    id("skrape.convention.kover")
}

dependencies {
    provided(projects.htmlParser)
    provided(projects.assertions)
    provided(libs.spring.webmvc)
    provided(libs.spring.test)
    provided(libs.javax.servlet.api)
}

// TODO: use https://github.com/nebula-plugins/gradle-extra-configurations-plugin to get provided configuration in gradle
fun DependencyHandlerScope.provided(dependencyNotation: Any) {
    compileOnly(dependencyNotation)
    testCompileOnly(dependencyNotation)
    runtimeOnly(dependencyNotation)
}
