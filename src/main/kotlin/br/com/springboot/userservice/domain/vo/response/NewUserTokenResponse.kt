package br.com.springboot.userservice.domain.vo.response

import java.util.UUID

data class NewUserTokenResponse(
    val id: UUID,
    val email: String,
)
