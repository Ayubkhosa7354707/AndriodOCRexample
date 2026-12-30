plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
    id("com.google.dagger.hilt.android") version "2.60.1" apply true
    id("com.google.devtools.ksp")
}

android {
    namespace = "com.ayub.khosa.andriodocrexample"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "com.ayub.khosa.andriodocrexample"
        minSdk = 31
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            optimization {
                enable = true
                packageScope = setOf("androidx.**", "kotlin.**", "kotlinx.**")
            }
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    buildFeatures {
        compose = true
    }
    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
            resources.excludes.add("META-INF/*")

        }
    }
}

dependencies {
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.runtime)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.databinding.compiler)
    implementation(libs.androidx.emoji2.emojipicker)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.play.services.mlkit.text.recognition)
    implementation(libs.play.services.mlkit.text.recognition.common)
    implementation(libs.vision.common)
    testImplementation(libs.junit)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
    debugImplementation(libs.androidx.compose.ui.tooling)

    // material.icons.filled.Visibility
    implementation("androidx.compose.material:material-icons-extended:1.7.8")

//    Navigation with Compose
    implementation("androidx.navigation:navigation-compose:2.9.6")

    // ViewModel
    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.10.0")
// LiveData
    implementation("androidx.lifecycle:lifecycle-livedata-ktx:2.10.0")

    // dagger hilt
    implementation("com.google.dagger:hilt-android:2.60.1")
    ksp("com.google.dagger:hilt-compiler:2.60.1")
    annotationProcessor("androidx.room:room-compiler:2.8.5")
    //    Inject ViewModel objects with Hilt
    implementation("androidx.hilt:hilt-navigation-compose:1.4.0")
    // coil image loading library
    implementation("io.coil-kt:coil-compose:2.0.0-rc01")

    implementation("androidx.datastore:datastore-preferences:1.0.0")

    implementation("cz.adaptech.tesseract4android:tesseract4android:4.9.0")


    implementation("com.github.Tanish-Ranjan:crop-kit:1.1.0")

}