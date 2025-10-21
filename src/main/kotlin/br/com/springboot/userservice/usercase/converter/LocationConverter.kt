package br.com.springboot.userservice.usercase.converter

import br.com.springboot.userservice.domain.entity.Location
import br.com.springboot.userservice.domain.entity.User
import br.com.springboot.userservice.domain.vo.request.CreateOrUpdateLocationRequest
import br.com.springboot.userservice.domain.vo.request.NewLocationRequest
import br.com.springboot.userservice.domain.vo.response.LocationResponse
import org.springframework.stereotype.Component

@Component
class LocationConverter {
    fun convert(locationRequest: NewLocationRequest, user: User): Location =
        Location(
            locationType = locationRequest.locationType,
            postalCode = locationRequest.postalCode,
            street = locationRequest.street,
            number = locationRequest.number,
            complement = locationRequest.complement,
            neighborhood = locationRequest.neighborhood,
            city = locationRequest.city,
            state = locationRequest.state,
            country = locationRequest.country,
            owner = user
        )

    fun convertResponse(location: Location): LocationResponse =
        LocationResponse(
            locationId = location.locationId,
            locationType = location.locationType,
            postalCode = location.postalCode,
            street = location.street,
            number = location.number,
            complement = location.complement,
            neighborhood = location.neighborhood,
            city = location.city,
            state = location.state,
            country = location.country
        )

    fun locationToMonitorService(location: Location): CreateOrUpdateLocationRequest =
        CreateOrUpdateLocationRequest(
            locationId = location.locationId,
            ownerName = location.owner.name,
            ownerEmail = location.owner.email,
            locationType = location.locationType
        )
}