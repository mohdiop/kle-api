package com.kle.api.entity

import com.kle.api.enumeration.LicenseCategory
import jakarta.persistence.*
import java.time.LocalDate
import java.util.*

@Entity
class RenterProfile(
    @field:Id
    var id: UUID? = null,

    @field:OneToOne
    @field:MapsId
    @field:JoinColumn(name = "user_id")
    var user: User,

    @field:Column
    var licenseNumber: String? = null,

    @field:Enumerated(EnumType.STRING)
    var licenseCategory: LicenseCategory? = null,

    @field:Column
    var licenseSeniority: Int? = null,

    @field:Column
    var licenseExpiration: LocalDate? = null,

    @field:Column(nullable = false)
    var licenseVerified: Boolean = false
)
