package com.kle.api.entity

import com.kle.api.enumeration.EvaluatorType
import jakarta.persistence.*
import java.util.*

@Entity
class Review(
    @field:Id
    @field:GeneratedValue(strategy = GenerationType.UUID)
    var id: UUID? = null,

    @field:ManyToOne
    @field:JoinColumn(name = "reservation_id", nullable = false)
    var reservation: Reservation,

    @field:Enumerated(EnumType.STRING)
    var authorType: EvaluatorType,

    @field:Column(nullable = false)
    var rating: Double,

    @field:ElementCollection
    var signals: MutableList<String> = mutableListOf(),

    @field:Column
    var comment: String? = null
)
