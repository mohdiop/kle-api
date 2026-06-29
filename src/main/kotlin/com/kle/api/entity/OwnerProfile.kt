package com.kle.api.entity

import jakarta.persistence.*
import java.util.*

@Entity
class OwnerProfile(
    @field:Id
    var id: UUID? = null,

    @field:OneToOne
    @field:MapsId
    @field:JoinColumn(name = "user_id")
    var user: User,

    @field:ElementCollection
    var identityDocsUrls: MutableList<String> = mutableListOf(),

    @field:Column
    var paymentAccount: String? = null,

    @field:Column(nullable = false)
    var vehicleCount: Int = 0
)
