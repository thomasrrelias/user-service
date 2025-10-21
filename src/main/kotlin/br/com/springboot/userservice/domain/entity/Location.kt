package br.com.springboot.userservice.domain.entity

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToMany
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import java.util.UUID

@Entity
@Table(name = "location")
class Location (
    @Id
    @Column(nullable = false, unique = true)
    val locationId: UUID = UUID.randomUUID(),
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    val locationType: LocationType,
    @Column(nullable = false)
    val postalCode: String,
    @Column(nullable = false)
    val street: String,
    @Column(nullable = false)
    val number: Long,
    @Column(nullable = true)
    val complement: String?,
    @Column(nullable = false)
    val neighborhood: String,
    @Column(nullable = false)
    val city: String,
    @Column(nullable = false)
    val state: String,
    @Column(nullable = false)
    val country: String,
    @ManyToOne
    @JoinColumn(name = "owner_id", nullable = false)
    val owner: User

)