package com.kle.api.entity

import com.kle.api.enumeration.DepositStatus
import jakarta.persistence.*
import java.math.BigDecimal
import java.util.*

@Entity
class SecurityDeposit(
    @field:Id
    @field:GeneratedValue(strategy = GenerationType.UUID)
    var id: UUID? = null,

    @field:OneToOne
    @field:JoinColumn(name = "reservation_id", nullable = false)
    var reservation: Reservation,

    @field:Column(nullable = false)
    var blockedAmount: BigDecimal,

    @field:Enumerated(EnumType.STRING)
    var status: DepositStatus = DepositStatus.LOCKED,

    @field:Column(nullable = false)
    var mobilizedAmount: BigDecimal = BigDecimal.ZERO,

    @field:Column
    var reason: String? = null
)
