plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.commit451.firestoreadapter.sample"
    compileSdk = 37

    defaultConfig {
        applicationId = "com.commit451.firestoreadapter.sample"
        // appcompat 1.8 requires API 23; the library still supports API 24.
        minSdk = 24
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
    implementation(libs.appcompat)
    implementation(libs.recyclerview)
    implementation(libs.cardview)
    implementation(libs.material)
    implementation(libs.firebase.firestore)
    implementation(project(":firestoreadapter"))
}
