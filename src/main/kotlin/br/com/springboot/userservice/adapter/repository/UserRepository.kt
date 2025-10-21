package br.com.springboot.userservice.adapter.repository

import br.com.springboot.userservice.domain.entity.User
import java.util.UUID
import org.springframework.data.jpa.repository.JpaRepository

interface UserRepository : JpaRepository<User, UUID> {

    fun findByEmail(email: String): User?
    fun findByUserId(userId: UUID): User?
}