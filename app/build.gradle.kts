import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.android.application)
    alias(core.plugins.kotlin.parcelize)
    alias(core.plugins.kotlin.serialization)
}

val javaVersion = rootProject.extra["javaVersion"] as JavaVersion

android {
    namespace = "com.infomaniak.meet"
    compileSdk = 37

    defaultConfig {
        applicationId = "com.infomaniak.meet"
        minSdk = 27
        targetSdk = 37
        versionCode = 2_008_001_01
        versionName = "2.8.1"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    flavorDimensions.add("distribution")
    productFlavors {
        create("standard") {
            isDefault = true
        }
        create("fdroid")
    }

    buildTypes {
        getByName("release") {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(
                    getDefaultProguardFile("proguard-android-optimize.txt"),
                    "proguard-rules.pro"
            )
        }
    }

    compileOptions {
        sourceCompatibility = javaVersion
        targetCompatibility = javaVersion
    }

    buildFeatures {
        viewBinding = true
        buildConfig = true
    }
}

kotlin {
    compilerOptions {
        jvmTarget.set(JvmTarget.fromTarget(javaVersion.toString()))
    }
}

dependencies {
    implementation(core.infomaniak.core.common)
    implementation(core.infomaniak.core.inappupdate)
    implementation(core.infomaniak.core.network)
    implementation(core.infomaniak.core.ui.view)
    implementation(core.infomaniak.core.ui.view.edgetoedge)

    implementation(fileTree(mapOf("dir" to "libs", "include" to listOf("*.jar"))))
    implementation(libs.kotlin.stdlib.jdk8)
    implementation(core.kotlinx.coroutines.android)
    implementation(core.kotlinx.serialization.json)

    implementation(core.appcompat)
    implementation(core.constraintlayout)
    implementation(core.androidx.core.ktx)
    implementation(core.androidx.lifecycle.viewmodel.ktx)
    implementation(libs.preference.ktx)

    implementation(core.material)
    implementation(core.progress.button)

    implementation(libs.jitsi.meet.sdk) {
        exclude(group = "com.google.firebase")
        exclude(group = "com.android.installreferrer")
    }
}
