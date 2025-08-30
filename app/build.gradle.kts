plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)

    id("com.google.gms.google-services")
    id("com.google.firebase.crashlytics")
}

android {
    namespace = "com.bluetooth.device.battery.indicator.widget"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.bluetooth.device.battery.indicator.widget"
        minSdk = 24
        targetSdk = 35
        versionCode = 9
        versionName = "1.9"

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
        dataBinding = true
        buildConfig = true
    }
}

dependencies {

//    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
//    androidTestImplementation(libs.androidx.espresso.core)

    implementation(libs.lottie)
    implementation("com.github.yehiahd:FastSave-Android:1.0.6")
    implementation("com.github.skydoves:progressview:1.1.3")
    implementation("androidx.multidex:multidex:2.0.1")

    implementation(libs.billing)
    implementation(libs.espresso.core.v351)

    implementation(libs.play.services.vision)

    implementation(libs.review)
    //noinspection UseTomlInstead
    implementation("com.onesignal:OneSignal:5.1.6")
    implementation(libs.user.messaging.platform)
    implementation(libs.play.services.ads)
    implementation(libs.audience.network.sdk)
    implementation(libs.lifecycle.process)
    implementation(libs.lifecycle.extensions)
    implementation(libs.lifecycle.runtime)
    //noinspection LifecycleAnnotationProcessorWithJava8
    annotationProcessor("androidx.lifecycle:lifecycle-compiler:2.3.1")

    //FireBase
    implementation(libs.firebase.core)
    implementation(libs.firebase.config)
    implementation(libs.firebase.messaging)
    implementation(libs.firebase.crashlytics)
}