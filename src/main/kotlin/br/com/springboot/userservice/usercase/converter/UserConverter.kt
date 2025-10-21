package br.com.springboot.userservice.usercase.converter

import br.com.springboot.userservice.domain.entity.User
import br.com.springboot.userservice.domain.vo.request.ApiNewUserRequest
import br.com.springboot.userservice.domain.vo.request.CreateOrUpdateUserTokenRequest
import br.com.springboot.userservice.domain.vo.response.UserResponse
import java.util.UUID
import org.springframework.stereotype.Component

@Component
class UserConverter {

    fun convert(userRequest: ApiNewUserRequest, owner: User? = null): User =
        User(
            name = userRequest.name,
            cpf = userRequest.cpf,
            email = userRequest.email,
            phone = userRequest.phoneNumber,
            userType = userRequest.userType,
            owner = owner,
        )

    fun convertToToken(newUser: ApiNewUserRequest, userId: UUID): CreateOrUpdateUserTokenRequest =
        CreateOrUpdateUserTokenRequest(
            id = userId,
            email = newUser.email,
            password = newUser.password,
            profile = newUser.userType.name
        )

    fun convertToResponse(user: User): UserResponse =
        UserResponse(
            id = user.userId,
            name = user.name,
            cpf = user.cpf
        )
}