plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.derry.zhufeiyu_phonestatus"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.derry.zhufeiyu_phonestatus"
        minSdk = 24
        targetSdk = 35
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

    buildFeatures {
        viewBinding = true
    }
}

dependencies {
    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)
    implementation("org.greenrobot:eventbus:3.4.2") // ✅ 显式声明 EventBus
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
}







//plugins {
//    alias(libs.plugins.android.application)
//}
//
//android {
//    namespace = "com.derry.zhufeiyu_phonestatus"
//    compileSdk = 35
//
//    defaultConfig {
//        applicationId = "com.derry.zhufeiyu_phonestatus"
//        minSdk = 24
//        targetSdk = 35
//        versionCode = 1
//        versionName = "1.0"
//
//        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
//    }
//
//    buildTypes {
//        release {
//            isMinifyEnabled = false
//            proguardFiles(
//                getDefaultProguardFile("proguard-android-optimize.txt"),
//                "proguard-rules.pro"
//            )
//        }
//    }
//    compileOptions {
//        sourceCompatibility = JavaVersion.VERSION_11
//        targetCompatibility = JavaVersion.VERSION_11
//    }
//}
//
//dependencies {
//
//    implementation(libs.appcompat)
//    implementation(libs.material)
//    implementation(libs.activity)
//    implementation(libs.constraintlayout)
//    implementation(libs.greenrobot.eventbus)
//    implementation("org.greenrobot:eventbus:3.4.2")
//    testImplementation(libs.junit)
//    androidTestImplementation(libs.ext.junit)
//    androidTestImplementation(libs.espresso.core)
//}




//arg.greenrobot.eventbus.3.3.1
//implementation(libs.greenrobot.eventbus)
//implementation("org.greenrobot:eventbus:3.4.2")
