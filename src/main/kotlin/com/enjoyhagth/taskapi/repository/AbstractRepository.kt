package com.enjoyhagth.taskapi.repository

import org.springframework.data.repository.ListCrudRepository
import org.springframework.data.repository.NoRepositoryBean

@NoRepositoryBean
interface AbstractRepository<E> : ListCrudRepository<E, String>
