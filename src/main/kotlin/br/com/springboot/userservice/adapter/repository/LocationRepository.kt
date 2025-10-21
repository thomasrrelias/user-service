package br.com.springboot.userservice.adapter.repository

import br.com.springboot.userservice.domain.entity.Location
import java.util.UUID
import org.springframework.data.jpa.repository.JpaRepository

interface LocationRepository : JpaRepository<Location, UUID> {
}