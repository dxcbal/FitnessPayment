package com.fitnessclub.payment;

import com.fitnessclub.model.PaymentResult;

// Оплата через Kaspi
public class KaspiPayment implements PaymentStrategy, Refundable {
    private final String phone;

    public KaspiPayment(String phone) {
        this.phone = phone;
    }

    @Override
    public PaymentResult pay(double amount) {
        return PaymentResult.ok("Счёт на " + amount + " тг отправлен в Kaspi на номер " + phone
                + "\nОплата через Kaspi подтверждена");
    }

    @Override
    public PaymentResult refund(double amount) {
        return PaymentResult.ok("Возврат " + amount + " тг в Kaspi на номер " + phone);
    }

    @Override
    public String getName() {
        return "Kaspi";
    }
}
