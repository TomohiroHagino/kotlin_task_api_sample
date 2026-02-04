package com.enjoyhagth.taskapi.common.jpa

import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.data.domain.AuditorAware
import java.util.Optional

@Configuration
class JpaAuditingConfig {
    /**
     * @CreatedBy / @LastModifiedBy に設定する監査ユーザー名を提供する。
     * 認証機能を導入した場合は、ログインユーザー名を返すように変更する。
     */
    @Bean
    fun auditorAware(): AuditorAware<String> = AuditorAware {
        Optional.of("system")
    }
}
