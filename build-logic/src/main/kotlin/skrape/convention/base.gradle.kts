package skrape.convention

plugins {
    base
    id("com.adarshr.test-logger")
    id("skrape.convention.version-management")
}

description =
    "Common build config that can be applied to all subprojects. This should typically be language-independent."

if (project != rootProject) {
    group = rootProject.group
    version = rootProject.version
}

testlogger {
    setTheme("mocha-parallel")
    slowThreshold = 1000
    showStandardStreams = false
}
