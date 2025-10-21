package br.com.springboot.userservice.domain.entity

import br.com.springboot.userservice.utils.DataUtil
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.OneToMany
import jakarta.persistence.Table
import java.time.LocalDateTime
import java.util.UUID

@Entity
@Table(name = "users")
class User (
    @Id
    @Column(name = "user_id", nullable = false, unique = true)
    val userId: UUID = UUID.randomUUID(),
    @Column(nullable = false)
    var name: String,
    @Column(nullable = false, unique = true)
    var cpf: String,
    @Column(nullable = false, unique = true)
    var email: String,
    @Column(nullable = false, unique = true)
    var phone: String,
    @Column(nullable = false, name = "user_type")
    @Enumerated(EnumType.STRING)
    val userType: UserType,
    @Column(nullable = false, name = "created_at")
    val createdAt: LocalDateTime = DataUtil.dateTimeNow(),
    @OneToMany(mappedBy = "owner")
    val locations: List<Location> = emptyList(),
    @ManyToOne
    @JoinColumn(name = "owner_id")
    var owner: User? = null,
    @OneToMany(mappedBy = "owner")
    val viewers: MutableSet<User> = mutableSetOf()
)