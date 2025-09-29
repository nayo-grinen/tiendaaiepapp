plugins {
<<<<<<< HEAD
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    // puedes dejar compose habilitado, no molesta
    alias(libs.plugins.kotlin.compose)
=======
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.plugin.compose")
    id("com.google.gms.google-services")
>>>>>>> 2679e68 (primera subida)
}

android {
    namespace = "com.example.myapplication"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.myapplication"
        minSdk = 24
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
    kotlinOptions { jvmTarget = "11" }

    buildFeatures {
        compose = true // puedes dejarlo en true
<<<<<<< HEAD
        // No usamos viewBinding aquí, pero si quieres: viewBinding = true
=======
        // viewBinding = true // si quisieras usar ViewBinding en XML
>>>>>>> 2679e68 (primera subida)
    }
}

dependencies {
<<<<<<< HEAD
    // 🔹 Lo tuyo (Compose / tests)…
=======
    // 🔹 Compose / runtime / tests (desde version catalogs)
>>>>>>> 2679e68 (primera subida)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    debugImplementation(libs.androidx.compose.ui.tooling)
    debugImplementation(libs.androidx.compose.ui.test.manifest)

<<<<<<< HEAD
    // 🔹 Necesario para Activities AppCompat + Material (XML)
    implementation("androidx.appcompat:appcompat:1.7.0")
    implementation("com.google.android.material:material:1.12.0")
// Navegación en Compose
    implementation("androidx.navigation:navigation-compose:2.8.0")
    implementation("androidx.datastore:datastore-preferences:1.1.1")

// Íconos (hamburguesa, etc.)
    implementation("androidx.compose.material:material-icons-extended:1.6.8")

    // 🔹 Google Sign-In (Registro con Gmail)
=======
    // 🔹 AppCompat + Material (XML)
    implementation("androidx.appcompat:appcompat:1.7.0")
    implementation("com.google.android.material:material:1.12.0")

    // 🔹 Navegación en Compose
    implementation("androidx.navigation:navigation-compose:2.8.0")

    // 🔹 DataStore (preferencias)
    implementation("androidx.datastore:datastore-preferences:1.1.1")
    implementation("androidx.compose.material3:material3:1.3.0")
    // 🔹 Firebase (un solo BOM)
    implementation(platform("com.google.firebase:firebase-bom:34.3.0"))
    implementation("com.google.firebase:firebase-analytics")
    implementation("com.google.firebase:firebase-auth")
    implementation("com.google.firebase:firebase-database")

    // 🔹 Google Sign-In (si usas registro con Gmail)
>>>>>>> 2679e68 (primera subida)
    implementation("com.google.android.gms:play-services-auth:21.2.0")

    // 🔹 Fused Location Provider (GPS para distancia)
    implementation("com.google.android.gms:play-services-location:21.3.0")
<<<<<<< HEAD
=======

    // 🔹 Íconos extendidos para Compose
    implementation("androidx.compose.material:material-icons-extended")
>>>>>>> 2679e68 (primera subida)
}
