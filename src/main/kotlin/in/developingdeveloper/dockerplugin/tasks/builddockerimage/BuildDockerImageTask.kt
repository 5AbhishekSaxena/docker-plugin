package `in`.developingdeveloper.dockerplugin.tasks.builddockerimage

import `in`.developingdeveloper.dockerplugin.extensions.PluginProperties
import `in`.developingdeveloper.dockerplugin.tasks.SimpleTask
import `in`.developingdeveloper.dockerplugin.tasks.TaskRegisterer
import `in`.developingdeveloper.dockerplugin.utils.dockerExec
import org.gradle.api.Project
import org.gradle.kotlin.dsl.getByType

@Suppress("DEPRECATION")
open class BuildDockerImageTask : SimpleTask() {

    override fun task() {
        val extension = project.extensions.getByType<PluginProperties>()

        val (imageName, version) = getVersionAndName(extension.buildImage.imageName)
        val imageNameWithVersion = "$imageName:$version"
        val imageNameForLatest = "$imageName:latest"

        logger.lifecycle("Building Docker image: $imageNameWithVersion")
        try {
            project.exec {
                dockerExec(
                    project,
                    "build",
                    "-t",
                    imageNameWithVersion,
                    project.layout.projectDirectory.asFile.absolutePath
                )
            }
            logger.lifecycle("Docker image built successfully: $imageNameWithVersion")
        } catch (exception: Exception) {
            logger.error("ERROR: Failed to build Docker image: $imageNameWithVersion")
            throw exception
        }

        logger.lifecycle("Tagging Docker image as: $imageNameForLatest")
        try {
            project.exec {
                dockerExec(project, "tag", imageNameWithVersion, imageNameForLatest)
            }
            logger.lifecycle("Docker image tagged successfully: $imageNameForLatest")
        } catch (exception: Exception) {
            logger.error("ERROR: Failed to tag Docker image: $imageNameWithVersion")
            throw exception
        }
    }

    private fun getVersionAndName(overriddenImageName: String?): Pair<String, String> {
        if (!overriddenImageName.isNullOrBlank()) {
            val matchResult = imageNameWithVersionRegex.matchEntire(overriddenImageName)

            if (matchResult == null) {
                logger.error("Invalid image name format: $overriddenImageName. Use name:version.")
                throw IllegalArgumentException("Invalid image name format: $overriddenImageName. Use name:version.")
            }

            val imageName = matchResult.groupValues[1]
            val version = matchResult.groupValues[2]

            return imageName to version
        }

        return project.name to project.version.toString()
    }

    companion object {
        private val imageNameWithVersionRegex = "^(.+):(.+)$".toRegex()

        fun register(project: Project, group: String) {
            TaskRegisterer.register<BuildDockerImageTask>(
                project = project,
                group = group,
                name = "buildDockerImage",
                description = "Builds the Docker image for the application."
            )
        }
    }
}
