package com.enjoyhagth.taskapi.entity

import com.enjoyhagth.taskapi.common.jpa.AuditPopulator
import com.enjoyhagth.taskapi.enums.TaskStatus
import com.enjoyhagth.taskapi.model.Task
import jakarta.persistence.*
import java.time.LocalDateTime

@Entity
@Table(name = "tasks")
@EntityListeners(AuditPopulator::class)
data class TaskEntity(
    @Id
    val id: String = "",

    @Column(nullable = false)
    val title: String = "",

    val description: String? = null,

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    val status: TaskStatus = TaskStatus.PENDING,

    var createdAt: LocalDateTime? = null,
    var createdBy: String? = null,
    var updatedAt: LocalDateTime? = null,
    var updatedBy: String? = null,
) {
    fun toModel(): Task = Task(
        id = this.id,
        title = this.title,
        description = this.description,
        status = this.status,
        createdAt = this.createdAt,
        createdBy = this.createdBy,
        updatedAt = this.updatedAt,
        updatedBy = this.updatedBy,
    )

    companion object {
        fun of(model: Task): TaskEntity = TaskEntity(
            id = model.id,
            title = model.title,
            description = model.description,
            status = model.status,
            createdAt = model.createdAt,
            createdBy = model.createdBy,
            updatedAt = model.updatedAt,
            updatedBy = model.updatedBy,
        )
    }
}
