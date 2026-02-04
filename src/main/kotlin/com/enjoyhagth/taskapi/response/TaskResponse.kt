package com.enjoyhagth.taskapi.response

import com.enjoyhagth.taskapi.enums.TaskStatus
import com.enjoyhagth.taskapi.model.Task

data class TaskResponse(
    val id: String,
    val title: String,
    val description: String?,
    val status: TaskStatus,
) {
    constructor(model: Task) : this(
        id = model.id,
        title = model.title,
        description = model.description,
        status = model.status,
    )
}
