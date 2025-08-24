package `in`.developingdeveloper.dockerplugin.tasks

import org.gradle.api.Project
import org.gradle.api.tasks.TaskProvider
import org.gradle.kotlin.dsl.register

object TaskRegisterer {
    inline fun <reified T : SimpleTask> register(
        project: Project,
        group: String,
        name: String,
        description: String,
        noinline configure: T.() -> Unit = {}
    ): TaskProvider<T> {
        return project.tasks.register<T>(name) {
            this.group = group
            this.description = description
            configure()
        }
    }
}
