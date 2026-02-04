package com.enjoyhagth.taskapi.controller

import com.enjoyhagth.taskapi.common.exception.DataNotFoundException
import com.enjoyhagth.taskapi.request.PostTaskRequest
import com.enjoyhagth.taskapi.request.PutTaskRequest
import com.enjoyhagth.taskapi.response.TaskResponse
import com.enjoyhagth.taskapi.service.TaskService
import jakarta.validation.Valid
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("tasks")
class TaskController(
    private val service: TaskService,
) {

    @GetMapping
    fun read(): List<TaskResponse> {
        return service.readAll().map { TaskResponse(it) }
    }

    @GetMapping("{id}")
    fun readById(@PathVariable id: String): TaskResponse {
        val task = service.readById(id) ?: throw DataNotFoundException()
        return TaskResponse(task)
    }

    @PostMapping
    fun create(@Valid @RequestBody req: PostTaskRequest): TaskResponse {
        return TaskResponse(service.save(req.toModel()))
    }

    @PutMapping("{id}")
    fun update(
        @PathVariable id: String,
        @Valid @RequestBody req: PutTaskRequest,
    ): TaskResponse {
        val current = service.readById(id) ?: throw DataNotFoundException()
        return TaskResponse(service.save(req.toModel(current)))
    }

    @DeleteMapping("{id}")
    fun delete(@PathVariable id: String) {
        service.deleteById(id)
    }
}
