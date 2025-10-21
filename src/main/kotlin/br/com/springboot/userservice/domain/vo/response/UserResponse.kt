package br.com.springboot.userservice.domain.vo.response

import io.swagger.v3.oas.annotations.media.Schema
import java.util.UUID

data class UserResponse(
    val id: UUID,
    @Schema(example = "João S. Ramos")
    val name: String,
    @Schema(example = "456.919.900-39")
    val cpf: String,
)
