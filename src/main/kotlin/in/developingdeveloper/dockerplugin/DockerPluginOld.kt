package `in`.developingdeveloper.dockerplugin//package `in`.developingdeveloper.dockerplugin
//
//import org.gradle.api.Plugin
//import org.gradle.api.Project
//import org.gradle.api.tasks.Exec
//import org.gradle.kotlin.dsl.create
//import org.gradle.kotlin.dsl.getByType
//import org.gradle.kotlin.dsl.register
//import java.io.ByteArrayOutputStream
//
//
//class DockerPluginOld : Plugin<Project> {
//    override fun apply(project: Project) {
//        project.extensions.create<PluginConfig>("dockerPlugin")
//
//        project.tasks.register<Exec>("dockerCheck") {
//            group = "docker"
//            description = "Check if Docker is installed"
//
//            val output = ByteArrayOutputStream()
//            Exec.setStandardOutput = output
//            println("Starting dockerCheck task...")
//            dockerExec(project, "--version")
//            doLast {
//                println("Docker version: ${output.toString().trim()}")
//            }
//        }
//
//        project.tasks.register<Exec>("dockerCheck2") {
//            group = "docker"
//            description = "Checks if Docker is installed."
//
//            commandLine("docker", "--version")
//        }
//
//        project.tasks.register("dockerCheck3", Exec::class.java) {
//            group = "docker"
//            description = "Check if Docker is installed"
//
//            commandLine("docker", "--version")
//
//            // Optional: Show custom output
//            val output = ByteArrayOutputStream()
//            Exec.setStandardOutput = output
//            doLast {
//                println("Docker version: ${output.toString().trim()}")
//            }
//        }
//
////        DockerCheckTask.register(project, group = "docker")
//
//        project.tasks.register<Exec>("dockerCheck4") {
//            group = "docker"
//            description = "Checks if Docker is installed."
//
////            println("fromExtensions, dockerPath: ${extension.dockerPath}, imageName: ${extension.buildImage.imageName}")
//            val resolvedPath = resolveDockerPath(project)
//            commandLine(resolvedPath, "--version")
////            project.dockerExec("--version")
//        }
//    }
//
//    private fun resolveDockerPath(project: Project): String {
//        val config = project.extensions.getByType<PluginConfig>()
//        return project.findProperty("dockerPath") as? String
//            ?: config.dockerPath
//            ?: "docker"
//    }
//}
