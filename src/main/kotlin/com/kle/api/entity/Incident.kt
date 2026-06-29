package com.kle.api.entity

import com.kle.api.enumeration.IncidentType
import com.kle.api.enumeration.Responsibility
import com.kle.api.enumeration.Severity
import jakarta.persistence.*
import java.math.BigDecimal
import java.time.LocalDateTime
import java.util.*

@Entity
class Incident(
    @field:Id
    @field:GeneratedValue(strategy = GenerationType.UUID)
    var id: UUID? = null,

    @field:ManyToOne
    @field:JoinColumn(name = "reservation_id", nullable = false)
    var reservation: Reservation,

    @field:Enumerated(EnumType.STRING)
    var type: IncidentType,

    @field:Column(nullable = false)
    var date: LocalDateTime,

    @field:Column(nullable = false)
    var description: String,

    @field:Enumerated(EnumType.STRING)
    var severity: Severity,

    @field:Column
    var repairCost: BigDecimal? = null,

    @field:Column
    var totalLoss: Boolean = false,

    @field:Column
    var vehicleValueIfLoss: BigDecimal? = null,

    @field:Enumerated(EnumType.STRING)
    var responsibility: Responsibility,

    @field:Column
    var resolution: String? = null,

    @field:Column
    var resolutionTimeMinutes: Long? = null
)
