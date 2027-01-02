pluginManagement {
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}
plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "Valet"
include(":app")
include(":core:network")
include(":core:designsystem")
include(":chat:impl")
include(":chat:api")
include(":homefeed")
include(":dashboard")
include(":dashboard:impl")
include(":dashboard:api")
include(":homefeed:api")
include(":homefeed:impl")
include(":core:designsystem:api")
include(":core:designsystem:impl")
