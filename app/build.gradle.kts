plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)

    id("kotlin-kapt")
    id("com.google.dagger.hilt.android")
    id("androidx.navigation.safeargs.kotlin")
}

android {
    namespace = "com.rvcn.quinassignment"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.rvcn.quinassignment"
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
    kotlinOptions {
        jvmTarget = "11"
    }

    viewBinding{ enable= true}


    buildFeatures {
        buildConfig = true
    }


    flavorDimensions += "env"

    productFlavors {

        create("dev") {
            dimension = "env"

            buildConfigField(
                "String",
                "WEATHER_BASE_URL",
                "\"https://api.openweathermap.org/data/2.5/\""
            )
            buildConfigField(
                "String",
                "GEO_BASE_URL",
                "\"https://wft-geo-db.p.rapidapi.com/v1/geo/\""
            )

            buildConfigField(
                "String",
                "WEATHER_API_KEY",
                "\"aba037443eb3f1321b7f226faaa117bf\""
            )
            buildConfigField(
                "String",
                "GEO_API_KEY",
                "\"b7d7deea25msh061025e45b8e957p1c1091jsn83060077912f\""
            )
        }

        create("prod") {
            dimension = "env"

            buildConfigField(
                "String",
                "WEATHER_BASE_URL",
                "\"https://api.openweathermap.org/data/2.5/\""
            )
            buildConfigField(
                "String",
                "GEO_BASE_URL",
                "\"https://wft-geo-db.p.rapidapi.com/v1/geo/\""
            )

            buildConfigField(
                "String",
                "WEATHER_API_KEY",
                "\"aba037443eb3f1321b7f226faaa117bf\""
            )
            buildConfigField(
                "String",
                "GEO_API_KEY",
                "\"b7d7deea25msh061025e45b8e957p1c1091jsn83060077912f\""
            )
        }
    }
}

dependencies {

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)


// Lifecycle
    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.8.4")
    implementation("androidx.lifecycle:lifecycle-livedata-ktx:2.8.4")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.4")

    // Retrofit + Gson
    implementation("com.squareup.retrofit2:retrofit:2.11.0")
    implementation("com.squareup.retrofit2:converter-gson:2.11.0")

    // OkHttp
    implementation("com.squareup.okhttp3:logging-interceptor:4.12.0")

    // Coroutines
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.8.1")

    // Room
    implementation("androidx.room:room-ktx:2.6.1")
    kapt("androidx.room:room-compiler:2.6.1")

    // Hilt
    implementation("com.google.dagger:hilt-android:2.51")
    kapt("com.google.dagger:hilt-compiler:2.51")

    // Maps (for static preview)
    implementation("com.google.android.gms:play-services-maps:19.1.0")

    // Navigation Component
    implementation("androidx.navigation:navigation-fragment-ktx:2.7.7")
    implementation("androidx.navigation:navigation-ui-ktx:2.7.7")

    implementation("androidx.fragment:fragment-ktx:1.6.2")

    //Map dependency
    implementation("com.google.android.gms:play-services-maps:18.2.0")
}