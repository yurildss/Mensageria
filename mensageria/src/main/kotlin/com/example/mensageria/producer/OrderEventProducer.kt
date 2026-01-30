package com.example.mensageria.producer

import com.example.mensageria.config.RabbitMQConfig
import com.example.mensageria.model.OrderCreatedEvent
import org.springframework.amqp.rabbit.core.RabbitTemplate
import org.springframework.stereotype.Component

@Component
class OrderEventProducer(
    private val rabbitTemplate: RabbitTemplate
) {

    fun sendOrderCreatedEvent(event: OrderCreatedEvent) {
        rabbitTemplate.convertAndSend(
            RabbitMQConfig.ORDER_EXCHANGE,
            RabbitMQConfig.ORDER_CREATED_ROUTING_KEY,
            event
        )
    }
}