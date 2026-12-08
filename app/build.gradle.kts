// Koin Baju Demo v0.1.0 — app module.
// Game LAB offline buatan sendiri: saldo koin lokal (SharedPreferences),
// toko 6 baju, tombol misi +100, tombol TAMBAH KOIN (demo) +1000.
// Tanpa internet, tanpa iklan, tanpa tracker, tanpa root, tanpa library tambahan.
plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.muse.koinbaju"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.muse.koinbaju"
        minSdk = 26
        targetSdk = 36
        versionCode = 1
        versionName = "0.1.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }
}

dependencies {
}
