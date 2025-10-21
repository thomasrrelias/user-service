package br.com.springboot.userservice.adapter.client.http

import br.com.springboot.userservice.domain.vo.request.CreateOrUpdateUserTokenRequest
import br.com.springboot.userservice.domain.vo.response.NewUserTokenResponse
import org.springframework.cloud.openfeign.FeignClient
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestHeader

@FeignClient(
    value = "authSeviceClient",
    url = "\${auth-service.url}",
)
interface AuthServiceClient {
    @PostMapping("/user")
    fun createOrUpdateUser(
        @RequestBody createCreateOrUpdateUserRequest: CreateOrUpdateUserTokenRequest,
    ): NewUserTokenResponse

    @GetMapping("/auth/validate-token")
    fun validateToken(
        @RequestHeader("Authorization") token: String,
    ): ResponseEntity<String>

    @PostMapping("/auth/validate-profiles")
    fun validateProfiles(
        @RequestHeader("Authorization") token: String,
        @RequestBody requiredProfiles: List<String>,
    ): ResponseEntity<String>
}
