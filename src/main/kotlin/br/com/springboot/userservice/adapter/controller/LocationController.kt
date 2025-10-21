package br.com.springboot.userservice.adapter.controller

import br.com.springboot.userservice.adapter.client.http.AuthServiceClient
import br.com.springboot.userservice.domain.entity.UserType
import br.com.springboot.userservice.domain.vo.request.NewLocationRequest
import br.com.springboot.userservice.domain.vo.response.LocationResponse
import br.com.springboot.userservice.usercase.service.LocationService
import jakarta.validation.Valid
import java.util.UUID
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestHeader
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("locations")
class LocationController (
    private val locationService: LocationService,
    private val authServiceClient: AuthServiceClient,

    ) {

    @GetMapping("{userId}")
    fun getLocationbyUserId(
        @PathVariable userId: UUID,
        @RequestHeader("Authorization") token: String,
    ): ResponseEntity<List<LocationResponse>> {
        authServiceClient.validateProfiles(token, listOf(UserType.OWNER.name, UserType.VIEWER.name))
        return ResponseEntity.ok(locationService.getLocationByUserId(userId))
    }


    @PostMapping("{userId}")
    fun newLocation(
        @RequestHeader("Authorization") token: String,
        @PathVariable userId: UUID,
        @Valid @RequestBody
        newLocation: NewLocationRequest,
    ): ResponseEntity<LocationResponse>{
        authServiceClient.validateProfiles(token, listOf(UserType.OWNER.name))
        return ResponseEntity.ok(locationService.createLocation(userId, newLocation))
    }
}