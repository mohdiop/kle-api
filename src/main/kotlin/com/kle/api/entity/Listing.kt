package com.kle.api.entity

import com.kle.api.enumeration.OfferType
import jakarta.persistence.*
import java.math.BigDecimal
import java.time.LocalDateTime
import java.util.*

@Entity
class Listing(
    @field:Id
    @field:GeneratedValue(strategy = GenerationType.UUID)
    var id: UUID? = null,

    @field:ManyToOne
    @field:JoinColumn(name = "vehicle_id", nullable = false)
    var vehicle: Vehicle,

    @field:Enumerated(EnumType.STRING)
    var offerType: OfferType,

    @field:Column(nullable = false)
    var dailyRate: BigDecimal,

    @field:Column
    var halfDayRate: BigDecimal? = null,

    @field:Column
    var eventRate: BigDecimal? = null,

    @field:Column(nullable = false)
    var authorizedCirculationZone: String,

    @field:Column(nullable = false)
    var requiredDeposit: BigDecimal,

    @field:ElementCollection
    var availabilities: MutableList<LocalDateTime> = mutableListOf()
)
