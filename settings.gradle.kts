// Normalize the Android preferences location before AGP is applied.
//
// Some environments (including this machine's IDE launcher) export BOTH
// ANDROID_PREFS_ROOT and ANDROID_USER_HOME. AGP refuses to start when those two
// disagree, because ANDROID_PREFS_ROOT is the *parent* folder under which the
// ".android" directory is created, while ANDROID_USER_HOME points *directly* at
// the ".android" directory.
//
// If both are set, ANDROID_PREFS_ROOT is rewritten to the parent of
// ANDROID_USER_HOME so that both resolve to the exact same directory and AGP
// starts normally. This runs in settings.gradle.kts because it is evaluated
// before any plugin (including AGP) is applied.
run {
    val userHome = System.getenv("ANDROID_USER_HOME")
    val prefsRoot = System.getenv("ANDROID_PREFS_ROOT")
    if (!userHome.isNullOrBlank() && !prefsRoot.isNullOrBlank()) {
        val expectedPrefsRoot = java.io.File(userHome).parent
        if (expectedPrefsRoot != null && !prefsRoot.equals(expectedPrefsRoot, ignoreCase = true)) {
            System.setProperty("android.prefs.root", expectedPrefsRoot)
            logger.lifecycle(
                "Normalized ANDROID_PREFS_ROOT to '$expectedPrefsRoot' to match " +
                    "ANDROID_USER_HOME ('$userHome')."
            )
        }
    }
}

pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}
plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "0.10.0"
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "NewLauncher3"
include(":Launcher3")
