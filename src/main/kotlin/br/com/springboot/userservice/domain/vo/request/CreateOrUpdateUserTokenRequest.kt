package br.com.springboot.userservice.domain.vo.request

import com.fasterxml.jackson.databind.PropertyNamingStrategies
import com.fasterxml.jackson.databind.annotation.JsonNaming
import java.util.UUID

@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy::class)
data class CreateOrUpdateUserTokenRequest(
    val id: UUID,
    val email: String,
    val password: String,
    val profile: String,
)
