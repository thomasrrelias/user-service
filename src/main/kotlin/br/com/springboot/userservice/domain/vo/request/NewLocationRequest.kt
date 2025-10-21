package br.com.springboot.userservice.domain.vo.request

import br.com.springboot.userservice.domain.entity.LocationType
import com.fasterxml.jackson.databind.PropertyNamingStrategies
import com.fasterxml.jackson.databind.annotation.JsonNaming
import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull

@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy::class)
data class NewLocationRequest(
    @field:NotNull
    val locationType: LocationType,
    @Schema(example = "12284-420")
    val postalCode: String,
    @field:NotBlank
    val street: String,
    @field:NotNull
    val number: Long,
    val complement: String,
    @field:NotBlank
    val neighborhood: String,
    @field:NotBlank
    val city: String,
    @field:NotBlank
    val state: String,
    @field:NotBlank
    val country: String,
)
