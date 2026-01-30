package com.example.mensageria.consumer

import com.example.mensageria.model.OrderStatus
import com.example.mensageria.model.OrderCreatedEvent
import com.example.mensageria.repository.OrderRepository
import org.slf4j.LoggerFactory
import org.springframework.amqp.rabbit.annotation.RabbitListener
import org.springframework.stereotype.Component
import kotlin.random.Random

@Component
class OrderCreatedConsumer(
    private val orderRepository: OrderRepository
) {

    private val logger = LoggerFactory.getLogger(javaClass)

    @RabbitListener(queues = ["order.created.queue"])
    fun handle(event: OrderCreatedEvent) {

        logger.info("Evento recebido para pedido {}", event.orderID)

        val order = orderRepository.findById(event.orderID)
            .orElseThrow {
                IllegalStateException("Pedido não encontrado: ${event.orderID}")
            }

        order.status = OrderStatus.PROCESSING
        orderRepository.save(order)

        logger.info("Pedido {} em processamento", order.id)

        // Simulação de processamento
        Thread.sleep(2000)

        val success = Random.nextBoolean()

        order.status = if (success) {
            OrderStatus.COMPLETED
        } else {
            OrderStatus.FAILED
        }

        orderRepository.save(order)

        logger.info("Pedido {} finalizado com status {}", order.id, order.status)
    }
}
