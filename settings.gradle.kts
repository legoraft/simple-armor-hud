pluginManagement {
    repositories {
        mavenCentral()
        gradlePluginPortal()

        maven("https://maven.fabricmc.net/") { name = "FabricMC" }
        maven("https://maven.kikugie.dev/releases/") { name = "KiKuGie" }
    }
}

plugins {
    id("dev.kikugie.stonecutter") version "0.10"
    id("dev.kikugie.loom-back-compat") version "0.4.4"
}

stonecutter {
    create(rootProject) {
        versions("26.4.1", "26.2", "26.1", "1.21.11", "1.21.10")
        vcsVersion = "26.4.1"
    }
}

rootProject.name = "Simple Armor Hud"
