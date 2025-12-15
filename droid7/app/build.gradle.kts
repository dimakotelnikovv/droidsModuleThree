plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "com.example.droid7"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.droid7"
        minSdk = 36
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
    }
    buildFeatures {
        compose = true
    }
}

dependencies {
    implementation("androidx.navigation:navigation-compose:2.7.5")
    implementation("com.google.code.gson:gson:2.10.1")
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.ui.tooling.preview)
    implementation(libs.androidx.material3)

    // Unit tests (run on JVM/your computer)
    //testImplementation(libs.junit)
    //testImplementation("org.mockito:mockito-core:5.2.0") // ← ADD THIS
    //testImplementation("org.mockito.kotlin:mockito-kotlin:5.2.0") // ← ADD THIS
    //testImplementation("org.jetbrains.kotlinx:kotlinx-coroutines-test:1.7.1")

    //testImplementation("org.mockito:mockito-inline:5.2.0")

    testImplementation ("junit:junit:4.13.2")
    testImplementation ("org.mockito:mockito-core:4.0.0")
    testImplementation ("org.mockito.kotlin:mockito-kotlin:4.0.0")
    testImplementation ("org.jetbrains.kotlinx:kotlinx-coroutines-test:1.6.4")

    androidTestImplementation ("androidx.test.ext:junit:1.1.5")
    androidTestImplementation ("androidx.test.espresso:espresso-core:3.5.1")
    androidTestImplementation ("androidx.compose.ui:ui-test-junit4:1.5.4")
    androidTestImplementation ("androidx.compose.ui:ui-test-manifest:1.5.4")
    debugImplementation ("androidx.compose.ui:ui-test-manifest:1.5.4")

    //testImplementation(kotlin("test"))

    // Android instrumented tests (run on device/emulator)
    //androidTestImplementation(libs.androidx.junit)
    //androidTestImplementation(libs.androidx.espresso.core)
   // androidTestImplementation(platform(libs.androidx.compose.bom))
    //androidTestImplementation(libs.androidx.ui.test.junit4)
    //androidTestImplementation("org.mockito:mockito-core:5.2.0")
    //androidTestImplementation("org.jetbrains.kotlin:kotlin-test")
    //androidTestImplementation("org.mockito:mockito-android:5.2.0")
    //androidTestImplementation("org.mockito.kotlin:mockito-kotlin:5.2.0")
    //androidTestImplementation("org.mockito:mockito-inline:5.2.0")
   // androidTestImplementation("org.jetbrains.kotlinx:kotlinx-coroutines-test:1.7.1")
   // androidTestImplementation("androidx.navigation:navigation-testing:2.7.4")

    // Debug
    //debugImplementation(libs.androidx.ui.tooling)
   // debugImplementation(libs.androidx.ui.test.manifest)

    //testImplementation(kotlin("test"))
}