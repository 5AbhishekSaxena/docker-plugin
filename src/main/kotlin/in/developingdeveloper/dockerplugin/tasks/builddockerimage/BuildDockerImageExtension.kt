package `in`.developingdeveloper.dockerplugin.tasks.builddockerimage

open class BuildDockerImageExtension {
    var imageName: String? = null
        set(value) {
            require(!value.isNullOrBlank()) { "Image name must not be blank." }
            field = value
        }
}
