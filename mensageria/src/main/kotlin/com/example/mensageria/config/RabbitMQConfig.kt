package com.example.mensageria.config

import org.springframework.amqp.core.*
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class RabbitMQConfig {

    companion object {
        const val ORDER_EXCHANGE = "order.exchange"
        const val ORDER_CREATED_QUEUE = "order.created.queue"
        const val ORDER_CREATED_ROUTING_KEY = "order.created"
    }

    @Bean
    fun orderExchange(): DirectExchange =
        DirectExchange(ORDER_EXCHANGE)

    @Bean
    fun orderCreatedQueue(): Queue =
        QueueBuilder.durable(ORDER_CREATED_QUEUE).build()

    @Bean
    fun orderCreatedBinding(
        orderCreatedQueue: Queue,
        orderExchange: DirectExchange
    ): Binding =
        BindingBuilder
            .bind(orderCreatedQueue)
            .to(orderExchange)
            .with(ORDER_CREATED_ROUTING_KEY)
}
