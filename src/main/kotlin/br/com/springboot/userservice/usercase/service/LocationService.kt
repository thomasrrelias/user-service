package br.com.springboot.userservice.usercase.service

import br.com.springboot.userservice.adapter.client.http.MonitorServiceClient
import br.com.springboot.userservice.adapter.repository.LocationRepository
import br.com.springboot.userservice.domain.entity.UserType
import br.com.springboot.userservice.domain.vo.request.CreateOrUpdateLocationRequest
import br.com.springboot.userservice.domain.vo.request.NewLocationRequest
import br.com.springboot.userservice.domain.vo.response.LocationResponse
import br.com.springboot.userservice.usercase.converter.LocationConverter
import java.util.UUID
import org.springframework.http.ResponseEntity
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class LocationService(
    private val userService: UserService,
    private val locationConverter: LocationConverter,
    private val locationRepository: LocationRepository,
    private val monitorServiceClient: MonitorServiceClient
) {

    fun createLocation(userId: UUID, newLocation: NewLocationRequest): LocationResponse{
        val user = userService.getUser(userId)
        val location = locationConverter.convert(newLocation, user)
        locationRepository.save(location)
        monitorServiceClient.createOrUpdateLocation(locationConverter.locationToMonitorService(location))
        return locationConverter.convertResponse(location)
    }

    @Transactional
    fun getLocationByUserId(userId: UUID): List<LocationResponse>{
        val user = userService.getUser(userId)

        val locations = if (user.userType == UserType.VIEWER && user.owner != null) {
            user.owner!!.locations
        } else {
            user.locations
        }

        val response = locations.map {
           locationConverter.convertResponse(it)
        }

        return response
    }
}
