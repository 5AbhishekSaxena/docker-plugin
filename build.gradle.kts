plugins {
    kotlin("jvm") version "1.9.24"
    `kotlin-dsl`
    `java-gradle-plugin`
    `maven-publish`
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

publishing {
    publications {
        create<MavenPublication>("maven") {
            from(components["java"])
        }
    }

    repositories {
        maven {
            val repositoryPath = if (version.toString().endsWith("SNAPSHOT")) {
                "maven-snapshots"
            } else {
                "maven-releases"
            }
            url = uri("http://localhost:8081/repository/$repositoryPath/")
            isAllowInsecureProtocol = true

            credentials {
                username = project.findProperty("nexusUsername") as String? ?: System.getenv("NEXUS_USERNAME")
                password = project.findProperty("nexusPassword") as String? ?: System.getenv("NEXUS_PASSWORD")
            }
        }
    }
}
