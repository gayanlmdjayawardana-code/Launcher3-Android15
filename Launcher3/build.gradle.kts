plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("com.google.protobuf")
}

android {
    namespace = "com.android.launcher3"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.android.launcher3"
        minSdk = 35
        targetSdk = 35
        versionCode = 1
        versionName = "15.0"

        // NOTE: the `applicationId` manifest placeholder is injected automatically by AGP.

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    signingConfigs {
        getByName("debug") {
            // Launcher must be signed to be set as Home. Reuse the debug key.
        }
    }

    buildTypes {
        getByName("debug") {
            isMinifyEnabled = false
        }
        getByName("release") {
            isMinifyEnabled = false
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard.flags")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }

    sourceSets {
        getByName("main") {
            java.srcDirs(
                "src",
                "src_no_quickstep",
                "src_build_config",
                "src_plugins",
                "src_plugin_core",
                "src_flags",
                "src_stubs",
                "src_icons",
                "src_animation",
                // launcher-testing-shared classes (TestProtocol, ResourceUtils, ...)
                "tests/multivalentTests/shared",
            )
            // NOTE: InterpolatorsAndroidX.java (vendored from animationlib) was removed because it
            // depends on AOSP-internal androidx.core.animation classes that are not published to
            // Maven. It is only used by tests.
            res.srcDirs("res", "src_icons/res", "src_animation/res")
            manifest.srcFile("src/main/AndroidManifest.xml")
            // protos are picked up from the conventional src/main/proto location
            // (copies of protos/ + protos_overrides/)
        }
    }

    lint {
        // The AOSP lint baseline references platform-only checks; don't fail the build on lint.
        abortOnError = false
    }

    packaging {
        resources {
            excludes += setOf(
                "META-INF/AL2.0",
                "META-INF/LGPL2.1",
                "META-INF/LICENSE.md",
                "META-INF/LICENSE-notice.md",
            )
        }
    }
}

protobuf {
    protoc {
        artifact = "com.google.protobuf:protoc:3.25.3"
    }
    generateProtoTasks {
        all().forEach { task ->
            task.builtins {
                create("java") {
                    option("lite")
                }
            }
        }
    }
}

dependencies {
    implementation("androidx.annotation:annotation:1.8.1")
    implementation("androidx.core:core:1.13.1")
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.interpolator:interpolator:1.0.0")
    implementation("androidx.appcompat:appcompat:1.7.0")
    implementation("androidx.recyclerview:recyclerview:1.3.2")
    implementation("androidx.dynamicanimation:dynamicanimation:1.0.0")
    implementation("androidx.palette:palette:1.0.0")
    implementation("androidx.palette:palette-ktx:1.0.0")
    implementation("androidx.preference:preference:1.2.1")
    implementation("androidx.slice:slice-view:1.0.0")
    implementation("androidx.cardview:cardview:1.0.0")
    implementation("androidx.window:window:1.3.0")
    implementation("androidx.window:window-java:1.3.0")
    implementation("androidx.window:window-core:1.3.0")
    implementation("androidx.lifecycle:lifecycle-common:2.8.7")
    implementation("androidx.lifecycle:lifecycle-extensions:2.2.0")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.7")
    implementation("androidx.room:room-runtime:2.6.1")
    implementation("androidx.viewpager2:viewpager2:1.1.0")
    implementation("androidx.legacy:legacy-support-v4:1.0.0")
    implementation("com.google.android.material:material:1.12.0")
    implementation("com.google.protobuf:protobuf-javalite:3.25.3")
    implementation("androidx.test.uiautomator:uiautomator:2.3.0")
    implementation("androidx.media:media:1.7.0")
    implementation("androidx.percentlayout:percentlayout:1.0.0")
    implementation("androidx.legacy:legacy-preference-v14:1.0.0")
}
