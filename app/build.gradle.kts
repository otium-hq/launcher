import org.yaml.snakeyaml.Yaml

buildscript {
    dependencies { classpath(libs.snakeyaml) }
}

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.spotless)
    alias(libs.plugins.kover)
}

// Reason: cfg.yml is the single source of config; each top-level env becomes a product flavor
val cfg: Map<String, Map<String, Any>> = Yaml().load(rootProject.file("cfg.yml").readText())
val secretNames: List<String> =
    rootProject
        .file("template-secrets.env")
        .readLines()
        .filter { it.contains("=") }
        .map { it.substringBefore("=").trim() }

fun constantName(key: String): String = key.replace(Regex("([a-z])([A-Z])"), "$1_$2").uppercase()

android {
    namespace = "run.otium.launcher"
    compileSdk {
        version = release(37) { minorApiLevel = 2 }
    }

    defaultConfig {
        applicationId = "run.otium.launcher"
        minSdk = 30
        targetSdk = 37
        versionCode = 1
        versionName = "0.1.0"
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        // secrets come from the build environment, never from cfg.yml
        secretNames.forEach { name ->
            buildConfigField("String", name, "\"${System.getenv(name).orEmpty()}\"")
        }
    }

    buildFeatures {
        compose = true
        buildConfig = true
    }

    flavorDimensions += "env"
    productFlavors {
        cfg.forEach { (env, values) ->
            create(env) {
                dimension = "env"
                values.forEach { (key, value) ->
                    when (value) {
                        is Boolean -> buildConfigField("boolean", constantName(key), value.toString())
                        else -> buildConfigField("String", constantName(key), "\"$value\"")
                    }
                }
            }
        }
    }

    testOptions {
        unitTests.isIncludeAndroidResources = true
    }
}

kotlin {
    jvmToolchain(21)
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.lifecycle.viewmodel.compose)
    implementation(platform(libs.compose.bom))
    implementation(libs.compose.material3)

    testImplementation(libs.junit)
    testImplementation(libs.robolectric)
    testImplementation(libs.assertj)
    testImplementation(libs.mockk)
    testImplementation(libs.coroutines.test)
    testImplementation(platform(libs.compose.bom))
    testImplementation(libs.compose.ui.test.junit4)
    debugImplementation(libs.compose.ui.test.manifest)

    androidTestImplementation(libs.androidx.test.junit)
    androidTestImplementation(libs.assertj)
    androidTestImplementation(platform(libs.compose.bom))
    androidTestImplementation(libs.compose.ui.test.junit4)
}

spotless {
    kotlin {
        target("src/**/*.kt")
        // Reason: composables are PascalCase by Compose convention
        ktlint(libs.versions.ktlint.get())
            .editorConfigOverride(mapOf("ktlint_function_naming_ignore_when_annotated_with" to "Composable"))
    }
    kotlinGradle {
        target("*.gradle.kts")
        ktlint(libs.versions.ktlint.get())
    }
}

kover {
    reports {
        filters {
            excludes {
                // Reason: generated code, and the activity is covered by src/androidTest
                classes("*.BuildConfig", "*.MainActivity*", "*.ComposableSingletons\$MainActivityKt*")
            }
        }
        verify {
            rule { minBound(80) }
        }
    }
}
