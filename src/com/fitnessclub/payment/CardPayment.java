package com.fitnessclub.payment;

import com.fitnessclub.model.PaymentResult;

// Оплата банковской картой
public class CardPayment implements PaymentStrategy, Refundable {
    private final String cardNumber;

    public CardPayment(String cardNumber) {
        this.cardNumber = cardNumber.replaceAll("\\s", "");
    }

    @Override
    public PaymentResult pay(double amount) {
        if (!cardNumber.matches("\\d{16}")) {
            return PaymentResult.fail("Неверный номер карты");
        }
        return PaymentResult.ok("Оплата картой **** " + last4() + ": " + amount + " тг");
    }

    @Override
    public PaymentResult refund(double amount) {
        return PaymentResult.ok("Возврат " + amount + " тг на карту **** " + last4());
    }

    @Override
    public String getName() {
        return "Банковская карта";
    }

    private String last4() {
        return cardNumber.substring(cardNumber.length() - 4);
    }
}
