plugins {
    kotlin("jvm") version "2.4.21"
}

group = "de.quidrex"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    implementation("tools.jackson.module:jackson-module-kotlin:3.3.+")
    implementation("tools.jackson.dataformat:jackson-dataformat-yaml:3.3.+")
}

kotlin {
    jvmToolchain(25)
}

tasks.test {
    useJUnitPlatform()
}