package com.fitnessclub.model;

import com.fitnessclub.payment.PaymentStrategy;

// Заказ абонемента в фитнес-клуб.
// SRP: Order только хранит данные заказа и выбранный способ оплаты.
// Он ничего не печатает и не проводит оплату — это делает CheckoutService.
public class Order {
    private final String client;
    private final String membership;
    private final double price;
    private PaymentStrategy paymentStrategy; // зависимость от интерфейса (DIP)

    public Order(String client, String membership, double price) {
        if (price <= 0) {
            throw new IllegalArgumentException("Цена должна быть больше нуля");
        }
        this.client = client;
        this.membership = membership;
        this.price = price;
    }

    // Стратегию можно поменять в любой момент (например, не хватило наличных — платим через Kaspi)
    public void setPaymentStrategy(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    public String getClient() { return client; }
    public String getMembership() { return membership; }
    public double getPrice() { return price; }
    public PaymentStrategy getPaymentStrategy() { return paymentStrategy; }
}
