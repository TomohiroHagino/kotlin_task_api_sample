package com.enjoyhagth.taskapi.common.util

import com.github.f4b6a3.ulid.UlidCreator

object IdGenerator {
    fun ulid(): String = UlidCreator.getMonotonicUlid().toString()
}
