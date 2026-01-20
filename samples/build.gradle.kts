plugins {
    alias(libs.plugins.kotlin.jvm)
    application
}

repositories {
    mavenCentral()
}

group = "fun.j2k"
version = "0.1.0"

application {
    mainClass = "funn.j2k.samples.MainKt"
}

dependencies {
    implementation(project(":library"))
    testImplementation(kotlin("test"))
}

tasks.test {
    useJUnitPlatform()
}
kotlin {
    jvmToolchain(17)
}
