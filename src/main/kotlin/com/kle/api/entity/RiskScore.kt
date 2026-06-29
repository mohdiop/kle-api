package com.kle.api.entity

import com.kle.api.enumeration.RiskBand
import jakarta.persistence.*
import java.time.LocalDateTime
import java.util.*

@Entity
class RiskScore(
    @field:Id
    @field:GeneratedValue(strategy = GenerationType.UUID)
    var id: UUID? = null,

    @field:Column(nullable = false)
    var targetId: UUID, // renter or vehicle

    @field:Column(nullable = false)
    var score: Double,

    @field:Enumerated(EnumType.STRING)
    var band: RiskBand,

    @field:ElementCollection
    var factors: MutableList<String> = mutableListOf(),

    @field:Column(nullable = false)
    var calculationDate: LocalDateTime = LocalDateTime.now(),

    @field:Column
    var simulatedSelfDriveEligibility: Boolean = false
)
