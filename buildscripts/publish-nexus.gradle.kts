import org.gradle.api.publish.PublishingExtension
import org.gradle.api.publish.maven.MavenPublication

extensions.configure<PublishingExtension>("publishing") {
    repositories {
        maven {
            val nexusBaseUrl =
                project.findProperty("nexusUrl") as String?
                    ?: System.getenv("NEXUS_URL")
                    ?: "http://localhost:8081/repository"

            val repositoryPath =
                if (project.version.toString().endsWith("SNAPSHOT")) {
                    "maven-snapshots"
                } else {
                    "maven-releases"
                }

            url = uri("$nexusBaseUrl/$repositoryPath/")
            isAllowInsecureProtocol = true

            credentials {
                username =
                    project.findProperty("nexusUsername") as String?
                        ?: System.getenv("NEXUS_USERNAME")

                password =
                    project.findProperty("nexusPassword") as String?
                        ?: System.getenv("NEXUS_PASSWORD")
            }
        }
    }
}
