plugins {
    kotlin("jvm") version "2.4.21"
}

group = "de.quidrex"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
}

kotlin {
    jvmToolchain(25)
}

tasks.test {
    useJUnitPlatform()
}