package com.kle.api.entity

import com.kle.api.enumeration.DisputeStatus
import jakarta.persistence.*
import java.util.*

@Entity
class Dispute(
    @field:Id
    @field:GeneratedValue(strategy = GenerationType.UUID)
    var id: UUID? = null,

    @field:ManyToOne
    @field:JoinColumn(name = "reservation_id", nullable = false)
    var reservation: Reservation,

    @field:Column(nullable = false)
    var type: String,

    @field:Column(nullable = false)
    var openedById: UUID,

    @field:Enumerated(EnumType.STRING)
    var status: DisputeStatus = DisputeStatus.OPEN,

    @field:Column(nullable = false)
    var resolutionDetails: String? = null,

    @field:Column
    var resolutionTimeMinutes: Long? = null
)
