package br.com.springboot.userservice.usercase.exception

import java.util.UUID

class UserNotFoundException(userId: UUID) : RuntimeException("User $userId not found") {
}