package com.example.mensageria.repository

import com.example.mensageria.model.Order
import org.springframework.data.jpa.repository.JpaRepository
import java.util.UUID

interface OrderRepository: JpaRepository<Order, UUID> {
}