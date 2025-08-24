package `in`.developingdeveloper.dockerplugin.utils

import `in`.developingdeveloper.dockerplugin.extensions.PluginProperties
import org.gradle.api.Project
import org.gradle.kotlin.dsl.getByType
import org.gradle.process.ExecSpec

internal fun ExecSpec.dockerExec(project: Project, vararg args: String) {
    workingDir = project.projectDir
    val resolvedPath = resolveDockerPath(project)
    commandLine(resolvedPath, *args)
}

private fun resolveDockerPath(project: Project): String {
    val config = project.extensions.getByType<PluginProperties>()
    return project.findProperty("dockerPath") as? String
        ?: config.dockerPath
        ?: "docker"
}
