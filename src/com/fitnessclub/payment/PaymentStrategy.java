package com.fitnessclub.payment;

import com.fitnessclub.model.PaymentResult;

// Паттерн Strategy: общий интерфейс для всех способов оплаты.
// Order и CheckoutService работают только с этим интерфейсом (DIP)
// и не знают, какая именно оплата пришла (OCP).
public interface PaymentStrategy {
    PaymentResult pay(double amount);
    String getName();
}
