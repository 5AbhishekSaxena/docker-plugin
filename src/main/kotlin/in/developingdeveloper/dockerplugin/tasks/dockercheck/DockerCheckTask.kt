package `in`.developingdeveloper.dockerplugin.tasks.dockercheck

import `in`.developingdeveloper.dockerplugin.tasks.SimpleTask
import `in`.developingdeveloper.dockerplugin.tasks.TaskRegisterer
import `in`.developingdeveloper.dockerplugin.utils.dockerExec
import org.gradle.api.Project
import java.io.ByteArrayOutputStream

@Suppress("DEPRECATION")
open class DockerCheckTask : SimpleTask() {
    override fun task() {
        try {
            val output = ByteArrayOutputStream()
            project.exec {
                dockerExec(project, "info")
                standardOutput = output
                errorOutput = output
            }

            project.exec {
                dockerExec(project, "--version")
            }
            logger.lifecycle("Docker is installed and running.")
        } catch (exception: Exception) {
            logger.error("ERROR: Docker either not installed or not running.")
            throw exception
        }
    }

    companion object {
        fun register(project: Project, group: String) {
            TaskRegisterer.register<DockerCheckTask>(
                project = project,
                group = group,
                name = "dockerCheck",
                description = "Checks if Docker is installed and running."
            )
        }
    }
}
