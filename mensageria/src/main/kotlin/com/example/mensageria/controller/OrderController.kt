package com.example.mensageria.controller

import com.example.mensageria.model.Order
import com.example.mensageria.model.OrderCreatedEvent
import com.example.mensageria.model.OrderStatus
import com.example.mensageria.producer.OrderEventProducer
import com.example.mensageria.repository.OrderRepository
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController
import java.time.Instant
import java.time.LocalDateTime
import java.util.UUID

@RestController(value = "order")
class OrderController(
    private val repository: OrderRepository,
    private val producer: OrderEventProducer
) {

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun create() {
        val id = UUID.randomUUID()
        repository.save(Order(id = id, status = OrderStatus.PENDING))
        val event = OrderCreatedEvent(id, createdAt = Instant.now())

        producer.sendOrderCreatedEvent(event)
    }

}