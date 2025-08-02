package com.order.system.order.entity;

public enum OrderStatus {
    PENDING, // Ordine creato ma non ancora processato
    PROCESSING, // In lavorazione
    SHIPPED, // Spedito
    DELIVERED, // Consegnato
    CANCELLED // Annullato
}
