package com.example.mensageria.model

import java.time.Instant
import java.util.UUID

data class OrderCreatedEvent(
    val orderID: UUID,
    val createdAt: Instant,
)
