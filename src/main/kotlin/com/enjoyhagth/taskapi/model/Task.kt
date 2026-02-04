package com.enjoyhagth.taskapi.model

import com.enjoyhagth.taskapi.common.util.IdGenerator
import com.enjoyhagth.taskapi.enums.TaskStatus
import java.time.LocalDateTime

data class Task(
    val id: String = IdGenerator.ulid(),
    val title: String,
    val description: String? = null,
    val status: TaskStatus = TaskStatus.PENDING,
    val createdAt: LocalDateTime? = null,
    val createdBy: String? = null,
    val updatedAt: LocalDateTime? = null,
    val updatedBy: String? = null,
)
