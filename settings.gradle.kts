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
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "AppDangerScanner"
include(":app")
include(":domain")
include(":data")
include(":ui")

include(":feature:apps")
include(":feature:apps:risk")
include(":feature:apps:list")
include(":feature:apps:details")

include(":core:designsystem")
include(":core:ui_model")
include(":core:android")
include(":core:model")
include(":core:domain")
