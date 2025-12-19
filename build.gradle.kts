// 项目根目录的 build.gradle.kts
plugins {
    id("com.android.application") version "8.2.0" apply false
    id("org.jetbrains.kotlin.android") version "1.9.23" apply false  // 使用1.9.23
    id("com.google.devtools.ksp") version "1.9.23-1.0.20" apply false
    id("org.jetbrains.kotlin.plugin.parcelize") version "1.9.23" apply false
    id("com.google.dagger.hilt.android") version "2.48" apply false
}