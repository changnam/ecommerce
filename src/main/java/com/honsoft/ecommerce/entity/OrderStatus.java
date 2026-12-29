package com.honsoft.ecommerce.entity;

public enum OrderStatus {

    PENDING,       // Order created, payment not completed
    PAID,          // Payment completed
    PREPARING,     // Preparing products for shipment
    SHIPPED,       // Handed over to delivery company
    DELIVERED,     // Successfully delivered
    CANCELLED,     // Order cancelled
    REFUNDED       // Payment refunded
}