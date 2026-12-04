plugins {

    alias(libs.plugins.androidApplication)
    alias(libs.plugins.composeCompiler)
}

android {

    namespace = "au.com.woolworths.unicorn_factory.rickapp"
    compileSdk = 37

    defaultConfig {
        minSdk = 24
    }
}

println("Gradle files ARE source code. This is an easter egg. If you find it, tell the group a) where it is in the source code and b) how/where it appears.")

dependencies {
    implementation(project(":rick"))
    implementation(project(":rick-ui"))
    implementation("androidx.activity:activity-compose:1.9.3")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.7")
    implementation("androidx.compose.material3:material3-android:1.5.0")

}