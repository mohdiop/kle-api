package com.kle.api.entity

import com.kle.api.enumeration.PaymentOperator
import com.kle.api.enumeration.PaymentStatus
import com.kle.api.enumeration.TransactionType
import jakarta.persistence.*
import java.math.BigDecimal
import java.time.LocalDateTime
import java.util.*

@Entity
class Transaction(
    @field:Id
    @field:GeneratedValue(strategy = GenerationType.UUID)
    var id: UUID? = null,

    @field:ManyToOne
    @field:JoinColumn(name = "reservation_id", nullable = false)
    var reservation: Reservation,

    @field:Enumerated(EnumType.STRING)
    var type: TransactionType,

    @field:Column(nullable = false)
    var amount: BigDecimal,

    @field:Enumerated(EnumType.STRING)
    var operator: PaymentOperator,

    @field:Enumerated(EnumType.STRING)
    var status: PaymentStatus,

    @field:Column(nullable = false)
    var timestamp: LocalDateTime = LocalDateTime.now(),

    @field:Column
    var failureOrDispute: Boolean = false
)
