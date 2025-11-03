plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.baitaprecyclerview"
    // Sửa compileSdk thành 34
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.baitaprecyclerview"
        // Sửa minSdk thành một giá trị hợp lý, ví dụ 24
        minSdk = 26
        // Sửa targetSdk thành 34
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
        sourceCompatibility = JavaVersion.VERSION_1_8 // Nên dùng 1.8 hoặc 11
        targetCompatibility = JavaVersion.VERSION_1_8 // Nên dùng 1.8 hoặc 11
    }
    // Thêm dòng này nếu bạn dùng ViewBinding (khuyến khích)
    buildFeatures {
        viewBinding = true
    }
}

dependencies {
    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)

    // THÊM CÁC DÒNG SAU ĐÂY
    // Thư viện cho RecyclerView
    implementation("androidx.recyclerview:recyclerview:1.3.2")
    // Thư viện Glide để tải ảnh
    implementation("com.github.bumptech.glide:glide:4.16.0")


    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
}
