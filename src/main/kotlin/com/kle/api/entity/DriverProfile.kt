package com.kle.api.entity

import jakarta.persistence.*
import java.util.*

@Entity
class DriverProfile(
    @field:Id
    var id: UUID? = null,

    @field:OneToOne
    @field:MapsId
    @field:JoinColumn(name = "user_id")
    var user: User,

    @field:Column(nullable = false)
    var professionalLicense: Boolean = false,

    @field:Column
    var experienceYears: Double? = null,

    @field:ManyToOne
    @field:JoinColumn(name = "owner_id")
    var attachedOwner: User? = null
)
