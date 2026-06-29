package com.kle.api.entity

import com.kle.api.enumeration.OfferType
import com.kle.api.enumeration.ReservationStatus
import jakarta.persistence.*
import java.math.BigDecimal
import java.time.LocalDateTime
import java.util.*

@Entity
class Reservation(
    @field:Id
    @field:GeneratedValue(strategy = GenerationType.UUID)
    var id: UUID? = null,

    @field:ManyToOne
    @field:JoinColumn(name = "listing_id", nullable = false)
    var listing: Listing,

    @field:ManyToOne
    @field:JoinColumn(name = "renter_id", nullable = false)
    var renter: User,

    @field:Enumerated(EnumType.STRING)
    var offerType: OfferType,

    @field:Column(nullable = false)
    var startDate: LocalDateTime,

    @field:Column(nullable = false)
    var endDate: LocalDateTime,

    @field:Column(nullable = false)
    var pickupLocation: String,

    @field:Column(nullable = false)
    var returnLocation: String,

    @field:Column(nullable = false)
    var totalAmount: BigDecimal,

    @field:Column(nullable = false)
    var commission: BigDecimal,

    @field:Column(nullable = false)
    var blockedDeposit: BigDecimal,

    @field:Enumerated(EnumType.STRING)
    var status: ReservationStatus = ReservationStatus.CONFIRMED,

    @field:Column(nullable = false)
    var noShow: Boolean = false,

    @field:Column
    var cancellationReason: String? = null
)
