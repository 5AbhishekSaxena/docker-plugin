package `in`.developingdeveloper.dockerplugin.extensions

import `in`.developingdeveloper.dockerplugin.tasks.builddockerimage.BuildDockerImageExtension
import org.gradle.api.tasks.Nested

@Suppress("unused")
open class PluginProperties {
    var dockerPath: String? = null

    @get:Nested
    val buildImage = BuildDockerImageExtension()

    fun buildImage(configurer: BuildDockerImageExtension.() -> Unit) {
        configurer(buildImage)
    }
}
