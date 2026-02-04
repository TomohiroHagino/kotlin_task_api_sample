package com.enjoyhagth.taskapi.request

import com.enjoyhagth.taskapi.enums.TaskStatus
import com.enjoyhagth.taskapi.model.Task
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull

data class PutTaskRequest(
    @field:NotBlank
    val title: String,
    val description: String? = null,
    @field:NotNull
    val status: TaskStatus,
) {
    fun toModel(current: Task): Task = Task(
        id = current.id,
        title = this.title,
        description = this.description,
        status = this.status,
        createdAt = current.createdAt,
        createdBy = current.createdBy,
    )
}
