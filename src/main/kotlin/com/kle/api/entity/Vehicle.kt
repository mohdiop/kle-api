package com.kle.api.entity

import com.kle.api.enumeration.VehicleStatus
import jakarta.persistence.*
import java.math.BigDecimal
import java.util.*

@Entity
class Vehicle(
    @field:Id
    @field:GeneratedValue(strategy = GenerationType.UUID)
    var id: UUID? = null,

    @field:ManyToOne
    @field:JoinColumn(name = "owner_id", nullable = false)
    var owner: User,

    @field:Column(nullable = false)
    var registrationNumber: String,

    @field:Column(nullable = false)
    var registrationVerified: Boolean = false,

    @field:Column(nullable = false)
    var brand: String,

    @field:Column(nullable = false)
    var model: String,

    @field:Column(nullable = false)
    var year: Int,

    @field:Column(nullable = false)
    var estimatedValue: BigDecimal,

    @field:Column(nullable = false)
    var licensePlate: String,

    @field:Column(nullable = false)
    var currentMileage: Int,

    @field:ElementCollection
    var equipment: MutableSet<String> = mutableSetOf(),

    @field:ElementCollection
    var referencePhotosUrls: MutableList<String> = mutableListOf(),

    @field:Column(nullable = false)
    var cityZone: String,

    @field:Enumerated(EnumType.STRING)
    var status: VehicleStatus = VehicleStatus.AVAILABLE
)
