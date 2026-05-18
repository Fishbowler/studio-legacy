rootProject.name = "studio-legacy"

pluginManagement {
    repositories {
        google()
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
    versionCatalogs {
        create("libs") {
            from(files("Maestro/gradle/libs.versions.toml"))
        }
    }
}

includeBuild("Maestro") {
    dependencySubstitution {
        substitute(module("dev.mobile:maestro-orchestra")).using(project(":maestro-orchestra"))
        substitute(module("dev.mobile:maestro-client")).using(project(":maestro-client"))
        substitute(module("dev.mobile:maestro-utils")).using(project(":maestro-utils"))
        substitute(module("dev.mobile:maestro-cli")).using(project(":maestro-cli"))
    }
}

include("server")
include("web")
