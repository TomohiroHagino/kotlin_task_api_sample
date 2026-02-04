package com.enjoyhagth.taskapi.service

import com.enjoyhagth.taskapi.common.exception.DataNotFoundException
import com.enjoyhagth.taskapi.entity.TaskEntity
import com.enjoyhagth.taskapi.model.Task
import com.enjoyhagth.taskapi.repository.TaskRepository
import jakarta.transaction.Transactional
import org.springframework.data.repository.findByIdOrNull
import org.springframework.stereotype.Service

@Service
@Transactional
class TaskService(
    private val repository: TaskRepository,
) {

    fun readAll(): List<Task> {
        return repository.findAllByOrderByIdDesc().map { it.toModel() }
    }

    fun readById(id: String): Task? {
        return repository.findByIdOrNull(id)?.toModel()
    }

    fun save(model: Task): Task {
        val entity = TaskEntity.of(model)
        return repository.save(entity).toModel()
    }

    fun deleteById(id: String) {
        val task = readById(id) ?: throw DataNotFoundException()
        repository.deleteById(task.id)
    }
}
