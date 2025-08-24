package `in`.developingdeveloper.dockerplugin.tasks

import org.gradle.api.DefaultTask
import org.gradle.api.tasks.TaskAction

abstract class SimpleTask : DefaultTask() {

    @TaskAction
    fun runTask() {
        task()
    }

    protected abstract fun task()
}
