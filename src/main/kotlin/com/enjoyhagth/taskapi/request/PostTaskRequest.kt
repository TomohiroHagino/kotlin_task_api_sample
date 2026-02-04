package com.enjoyhagth.taskapi.request

import com.enjoyhagth.taskapi.enums.TaskStatus
import com.enjoyhagth.taskapi.model.Task
import jakarta.validation.constraints.NotBlank

data class PostTaskRequest(
    @field:NotBlank
    val title: String,
    val description: String? = null,
) {
    fun toModel(): Task = Task(
        title = this.title,
        description = this.description,
        status = TaskStatus.PENDING,
    )
}
