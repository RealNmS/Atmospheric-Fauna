pluginManagement {
    repositories {
        mavenCentral()
        gradlePluginPortal()
        maven("https://maven.fabricmc.net/")
        maven("https://maven.kikugie.dev/releases") { name = "KikuGie Releases" }
        maven("https://maven.kikugie.dev/snapshots") { name = "KikuGie Snapshots" }
    }
}

plugins {
    // Check the latest version on https://stonecutter.kikugie.dev/blog/changes/0.10
    id("dev.kikugie.stonecutter") version "0.10.1"

    // Used for cross-compat for 26.1+ and older versions (https://codeberg.org/KikuGie/loom-back-compat)
    id("dev.kikugie.loom-back-compat") version "0.4.3"

    // Sometimes it is needed to make Gradle run at all, so it doesn't hurt to have
    // (https://github.com/gradle/foojay-toolchains)
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

stonecutter {
    create(rootProject) {
        // See https://stonecutter.kikugie.dev/wiki/start/#choosing-minecraft-versions
        version("1.20.1", "1.20")
        version("1.20.2", "1.20.2")
        version("1.20.3", "1.20.3")
        version("1.20.5", "1.20.5")
        version("1.21.1", "1.21")
        version("1.21.2", "1.21.2")
        version("1.21.4", "1.21.4")
        version("1.21.5", "1.21.5")
        version("1.21.6", "1.21.6")
        version("1.21.9", "1.21.9")
        version("1.21.11", "1.21.11")
        version("26.1.x", "26.1")
        version("26.2", "26.2")
        version("26.3", "26.3")
        version("26.4", "26.4")
        vcsVersion = "26.1.x"
    }
}

rootProject.name = "Atmospheric Fauna"
