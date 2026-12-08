package com.fitnessclub.payment;

import com.fitnessclub.model.PaymentResult;

// Оплата наличными (возврат не поддерживает — поэтому НЕ реализует Refundable)
public class CashPayment implements PaymentStrategy {
    private final double cash;

    public CashPayment(double cash) {
        this.cash = cash;
    }

    @Override
    public PaymentResult pay(double amount) {
        // LSP: при нехватке денег не бросаем исключение, а возвращаем «не прошло» —
        // так же, как другие стратегии. Order не нужно знать, что это именно наличные.
        if (cash < amount) {
            return PaymentResult.fail("Недостаточно наличных: дали " + cash + " тг, нужно " + amount + " тг");
        }
        return PaymentResult.ok("Оплата наличными: " + amount + " тг, сдача " + (cash - amount) + " тг");
    }

    @Override
    public String getName() {
        return "Наличные";
    }
}
