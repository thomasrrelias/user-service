package br.com.springboot.userservice.adapter.client.http

import br.com.springboot.userservice.domain.vo.request.CreateOrUpdateLocationRequest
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
    url = "\${monitor-service.url}",
)
interface MonitorServiceClient {
    @PostMapping
    fun createOrUpdateLocation(
        @RequestBody createCreateOrUpdateLocationRequest: CreateOrUpdateLocationRequest,
    )
}
