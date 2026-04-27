plugins {
    // Gunakan versi Kotlin terbaru yang stabil
    id("com.android.application") version "8.2.2" apply false
    id("com.android.library") version "8.2.2" apply false
    id("org.jetbrains.kotlin.android") version "1.9.22" apply false

    // Versi KSP harus match dengan Kotlin (1.9.22-1.0.17 contohnya)
    id("com.google.devtools.ksp") version "1.9.22-1.0.17" apply false
}