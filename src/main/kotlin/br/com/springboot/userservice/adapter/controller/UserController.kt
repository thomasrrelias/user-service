package br.com.springboot.userservice.adapter.controller

import br.com.springboot.userservice.domain.vo.request.ApiNewUserRequest
import br.com.springboot.userservice.domain.vo.response.NewUserTokenResponse
import br.com.springboot.userservice.domain.vo.response.UserResponse
import br.com.springboot.userservice.usercase.service.UserService
import jakarta.validation.Valid
import java.util.UUID
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("users")
class UserController(
    private val userService: UserService,
) {

    @GetMapping("{userId}")
    fun getUserbyId(
        @PathVariable userId: UUID,
    ): ResponseEntity<UserResponse> = ResponseEntity.ok(userService.getUserById(userId))


    @PostMapping
    fun newUser(
        @Valid @RequestBody
        newUser: ApiNewUserRequest,
    ): ResponseEntity<NewUserTokenResponse> =ResponseEntity.status(HttpStatus.CREATED).body(userService.createUser(newUser))
}