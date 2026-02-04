package com.enjoyhagth.taskapi.entity

import com.enjoyhagth.taskapi.enums.TaskStatus
import com.enjoyhagth.taskapi.model.Task
import jakarta.persistence.*
import org.springframework.data.annotation.CreatedBy
import org.springframework.data.annotation.CreatedDate
import org.springframework.data.annotation.LastModifiedBy
import org.springframework.data.annotation.LastModifiedDate
import org.springframework.data.jpa.domain.support.AuditingEntityListener
import java.time.LocalDateTime

@Entity
@Table(name = "tasks")
@EntityListeners(AuditingEntityListener::class)
class TaskEntity(
    @Id
    val id: String = "",

    @Column(nullable = false)
    val title: String = "",

    val description: String? = null,

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    val status: TaskStatus = TaskStatus.PENDING,

    @CreatedDate
    var createdAt: LocalDateTime? = null,
    @CreatedBy
    var createdBy: String? = null,
    @LastModifiedDate
    var updatedAt: LocalDateTime? = null,
    @LastModifiedBy
    var updatedBy: String? = null,
) {
    fun toModel(): Task = Task(
        id = id,
        title = title,
        description = description,
        status = status,
        createdAt = createdAt,
        createdBy = createdBy,
        updatedAt = updatedAt,
        updatedBy = updatedBy,
    )

    companion object {
        fun of(model: Task) = TaskEntity(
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
