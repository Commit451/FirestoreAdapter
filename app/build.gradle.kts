plugins {
    id("com.android.application")
}

android {
    namespace = "com.commit451.firestoreadapter.sample"
    compileSdk = 37

    defaultConfig {
        applicationId = "com.commit451.firestoreadapter.sample"
        // appcompat 1.8 requires API 23; the library still supports API 23.
        minSdk = 23
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro",
            )
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

dependencies {
    implementation("androidx.appcompat:appcompat:1.8.0")
    implementation("androidx.recyclerview:recyclerview:1.4.0")
    implementation("androidx.cardview:cardview:1.0.0")
    implementation("com.google.android.material:material:1.14.0")
    implementation("com.google.firebase:firebase-firestore:27.2.0")
    implementation(project(":firestoreadapter"))
}
