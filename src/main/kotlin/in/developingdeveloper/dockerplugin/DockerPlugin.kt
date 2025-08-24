package `in`.developingdeveloper.dockerplugin

import `in`.developingdeveloper.dockerplugin.extensions.PluginProperties
import `in`.developingdeveloper.dockerplugin.tasks.builddockerimage.BuildDockerImageTask
import `in`.developingdeveloper.dockerplugin.tasks.dockercheck.DockerCheckTask
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.create


@Suppress("unused")
class DockerPlugin : Plugin<Project> {
    override fun apply(project: Project) {
        project.extensions.create<PluginProperties>(PLUGIN_EXTENSION_NAME)
        DockerCheckTask.register(project, group = GROUP_DOCKER)
        BuildDockerImageTask.register(project, group = GROUP_DOCKER)
    }

    companion object {
        private const val PLUGIN_EXTENSION_NAME = "dockerPlugin"
        private const val GROUP_DOCKER = "docker"
    }
}
