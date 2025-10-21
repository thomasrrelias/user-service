package br.com.springboot.userservice.domain.vo.request

import br.com.springboot.userservice.domain.entity.UserType
import br.com.springboot.userservice.utils.annotations.Cpf
import com.fasterxml.jackson.databind.PropertyNamingStrategies
import com.fasterxml.jackson.databind.annotation.JsonNaming
import jakarta.validation.constraints.NotBlank
import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.constraints.Email
import jakarta.validation.constraints.Size
import java.util.UUID
import org.jetbrains.annotations.NotNull


@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy::class)
data class ApiNewUserRequest (
    @Schema(example = "João S. Ramos")
    @field:NotBlank
    val name: String,
    @Schema(example = "456.919.900-39")
    @field:Cpf
    val cpf: String,
    @field:NotBlank
    @field:Email
    val email: String,
    @field:Size(min = 7, max = 25)
    val phoneNumber: String,
    @field:NotNull
    val userType: UserType,
    @field:NotNull
    @field:NotBlank
    @Size(min = 8)
    val password: String,
    @field:NotNull
    @field:NotBlank
    @Size(min = 8)
    val passwordConfirmation: String,
    val owner: UUID?,
)
