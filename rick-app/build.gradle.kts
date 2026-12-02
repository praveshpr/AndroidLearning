
plugins {

    alias(libs.plugins.androidApplication)
    //id("org.jetbrains.kotlin.jvm") version "2.4.20"
   alias(libs.plugins.composeCompiler)
}

android {

    namespace = "au.com.wool.unicorn_factory.rickapp"
    compileSdk = 37
    defaultConfig{
        minSdk = 24
    }
}

dependencies {
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.runtime)
}
