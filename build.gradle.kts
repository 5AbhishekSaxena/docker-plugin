plugins {
    kotlin("jvm") version "1.9.24"
    `kotlin-dsl`
    `java-gradle-plugin`
    id("maven-publish")
}

group = "in.developingdeveloper"
version = "1.0.0"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
}

tasks.test {
    useJUnitPlatform()
}

java {
    withSourcesJar()
    withJavadocJar()
}

kotlin {
    jvmToolchain(17)
}

gradlePlugin {
    plugins {
        create("dockerPlugin") {
            id = "in.developingdeveloper.docker-plugin"
            implementationClass = "in.developingdeveloper.dockerplugin.DockerPlugin"
        }
    }
}

apply(from = "buildscripts/publish-nexus.gradle.kts")
