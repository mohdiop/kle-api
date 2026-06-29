package com.kle.api.entity

import com.kle.api.enumeration.KycStatus
import com.kle.api.enumeration.Language
import com.kle.api.enumeration.UserRole
import jakarta.persistence.*
import java.time.LocalDateTime
import java.util.*

@Entity
@Table(name = "users")
class User(
    @field:Id
    @field:GeneratedValue(strategy = GenerationType.UUID)
    var id: UUID? = null,

    @field:ElementCollection(fetch = FetchType.EAGER)
    @field:Enumerated(EnumType.STRING)
    var roles: MutableSet<UserRole> = mutableSetOf(),

    @field:Column(nullable = false)
    var fullName: String,

    @field:Column(nullable = false)
    var contact: String,

    @field:Enumerated(EnumType.STRING)
    var kycStatus: KycStatus = KycStatus.NOT_VERIFIED,

    @field:Column(nullable = false)
    var registrationDate: LocalDateTime = LocalDateTime.now(),

    @field:Enumerated(EnumType.STRING)
    var language: Language = Language.FRENCH,

    @field:Column
    var paymentReliabilityScore: Double? = null,

    @field:OneToOne(mappedBy = "user", cascade = [CascadeType.ALL])
    var ownerProfile: OwnerProfile? = null,

    @field:OneToOne(mappedBy = "user", cascade = [CascadeType.ALL])
    var renterProfile: RenterProfile? = null,

    @field:OneToOne(mappedBy = "user", cascade = [CascadeType.ALL])
    var driverProfile: DriverProfile? = null
)
