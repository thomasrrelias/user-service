package br.com.springboot.userservice.domain.vo.response

import br.com.springboot.userservice.domain.entity.LocationType
import java.util.UUID

data class LocationResponse(
    val locationId: UUID,
    val locationType: LocationType,
    val postalCode: String,
    val street: String,
    val number: Long,
    val complement: String? = null,
    val neighborhood: String,
    val city: String,
    val state: String,
    val country: String,
)
