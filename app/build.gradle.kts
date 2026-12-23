plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.svalerojgb.otodama"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "com.svalerojgb.otodama"
        minSdk = 30
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildFeatures {
        viewBinding = true
    }

    buildTypes {
        release {
            optimization {
                enable = false
            }
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    implementation(libs.activity.ktx)
    implementation(libs.appcompat)
    implementation(libs.constraintlayout)
    implementation(libs.material)
    implementation(libs.navigation.fragment)
    implementation(libs.navigation.ui)
    implementation(libs.recyclerview)

    // Lombok: compileOnly para no empaquetarlo innecesariamente dentro del APK
    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)

    // Retrofit + Gson
    implementation(libs.retrofit)
    implementation(libs.converter.gson)

    implementation(libs.material.v1120)

}


