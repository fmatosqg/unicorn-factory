plugins {
    id("org.jetbrains.kotlin.jvm")
    id("org.jetbrains.kotlin.plugin.serialization")
    application
}

println("aaa")

dependencies {

   implementation(project(":rick"))

    implementation(libs.kotlinx.serialization.json)

    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.10.2")

    testImplementation("org.jetbrains.kotlin:kotlin-test")
}



application {
    mainClass.set("au.com.woolworths.unicorn_factory.HelloKt")
}
