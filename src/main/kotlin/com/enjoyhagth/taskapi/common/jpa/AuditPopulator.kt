package com.enjoyhagth.taskapi.common.jpa

import jakarta.persistence.PrePersist
import jakarta.persistence.PreUpdate
import java.lang.reflect.Field
import java.time.LocalDateTime

class AuditPopulator {

    @PrePersist
    fun prePersist(entity: Any) {
        val now = LocalDateTime.now()
        setField(entity, "createdAt", now)
        setField(entity, "createdBy", "system")
        setField(entity, "updatedAt", now)
        setField(entity, "updatedBy", "system")
    }

    @PreUpdate
    fun preUpdate(entity: Any) {
        val now = LocalDateTime.now()
        setField(entity, "updatedAt", now)
        setField(entity, "updatedBy", "system")
    }

    private fun setField(entity: Any, fieldName: String, value: Any) {
        try {
            val field: Field = entity::class.java.getDeclaredField(fieldName)
            field.isAccessible = true
            if (field.get(entity) == null) {
                field.set(entity, value)
            } else if (fieldName.startsWith("updated")) {
                field.set(entity, value)
            }
        } catch (_: NoSuchFieldException) {
            // field does not exist, skip
        }
    }
}
