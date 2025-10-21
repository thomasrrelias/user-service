package br.com.springboot.userservice.usercase.service

import br.com.springboot.userservice.adapter.client.http.AuthServiceClient
import br.com.springboot.userservice.adapter.repository.UserRepository
import br.com.springboot.userservice.domain.entity.User
import br.com.springboot.userservice.domain.vo.request.ApiNewUserRequest
import br.com.springboot.userservice.domain.vo.response.NewUserTokenResponse
import br.com.springboot.userservice.domain.vo.response.UserResponse
import br.com.springboot.userservice.usercase.converter.UserConverter
import br.com.springboot.userservice.usercase.exception.UserAlreadyRegisteredException
import br.com.springboot.userservice.usercase.exception.UserNotFoundException
import br.com.springboot.userservice.utils.validator.UserValidator.samePassword
import br.com.springboot.userservice.utils.validator.UserValidator.validatePassword
import java.util.UUID
import org.springframework.stereotype.Service
import br.com.springboot.userservice.utils.validator.UserValidator.validatePhoneNumber

@Service
class UserService(
    private val userRepository: UserRepository,
    private val userConverter: UserConverter,
    private val authServiceClient: AuthServiceClient
) {
    companion object {
        private const val PHONE_INVALID = "Phone not valid. Please check."
        private const val PASSWORD_INVALID = "Password not valid. Please check."
        private const val PASSWORDS_DO_NOT_MATCH_ERROR = "Passwords do not match"
    }

    fun getUser(userId: UUID): User = userRepository.findByUserId(userId) ?: throw UserNotFoundException(userId)

    fun getUserById(userId: UUID): UserResponse =
        userConverter.convertToResponse(getUser(userId) )

    fun createUser(newUser: ApiNewUserRequest): NewUserTokenResponse {
        val ownerId = validateNewUser(newUser)
        val owner = ownerId?.let { userRepository.findByUserId(it) }
        val user = userConverter.convert(newUser, owner)
        userRepository.save(user)
        val userTokenRequest = userConverter.convertToToken(newUser, user.userId)
        return authServiceClient.createOrUpdateUser(userTokenRequest)
    }

    private fun validateNewUser(apiNewUserRequest: ApiNewUserRequest): UUID? {
        require(apiNewUserRequest.phoneNumber.validatePhoneNumber()){ PHONE_INVALID}
        require(apiNewUserRequest.password.samePassword(apiNewUserRequest.password)){ PASSWORDS_DO_NOT_MATCH_ERROR}
        require(apiNewUserRequest.password.validatePassword()){ PASSWORD_INVALID}
        val user = userRepository.findByEmail(apiNewUserRequest.email)
        user?.let { throw UserAlreadyRegisteredException() }
        return apiNewUserRequest.owner
    }

}
