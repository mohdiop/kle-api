package com.kle.api.entity

import com.kle.api.enumeration.FuelLevel
import com.kle.api.enumeration.InspectionType
import jakarta.persistence.*
import java.time.LocalDateTime
import java.util.*

@Entity
class Inspection(
    @field:Id
    @field:GeneratedValue(strategy = GenerationType.UUID)
    var id: UUID? = null,

    @field:ManyToOne
    @field:JoinColumn(name = "reservation_id", nullable = false)
    var reservation: Reservation,

    @field:Enumerated(EnumType.STRING)
    var type: InspectionType,

    @field:Column(nullable = false)
    var timestamp: LocalDateTime = LocalDateTime.now(),

    @field:Column
    var geolocation: String? = null,

    @field:Column(nullable = false)
    var recordedMileage: Int,

    @field:Enumerated(EnumType.STRING)
    var fuelLevel: FuelLevel,

    @field:ElementCollection
    var photoUrls: MutableList<String> = mutableListOf(),

    @field:ElementCollection
    var observedDamages: MutableList<String> = mutableListOf(),

    @field:Column
    var ownerSignature: String? = null,

    @field:Column
    var renterSignature: String? = null
)
