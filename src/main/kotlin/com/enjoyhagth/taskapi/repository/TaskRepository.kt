package com.enjoyhagth.taskapi.repository

import com.enjoyhagth.taskapi.entity.TaskEntity

interface TaskRepository : AbstractRepository<TaskEntity> {
    fun findAllByOrderByIdDesc(): List<TaskEntity>
}
