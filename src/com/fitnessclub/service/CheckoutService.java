package com.fitnessclub.service;

import com.fitnessclub.model.Order;
import com.fitnessclub.model.PaymentResult;
import com.fitnessclub.payment.PaymentStrategy;
import com.fitnessclub.payment.Refundable;

// Проведение оплаты заказа.
// SRP: только сценарий оплаты. DIP: зависит от интерфейсов PaymentStrategy и Notifier,
// конкретные классы передаются снаружи (из Main).
public class CheckoutService {
    private final Notifier notifier;

    public CheckoutService(Notifier notifier) {
        this.notifier = notifier;
    }

    public boolean checkout(Order order) {
        PaymentStrategy strategy = order.getPaymentStrategy();
        if (strategy == null) {
            notifier.send("Способ оплаты не выбран\n");
            return false;
        }

        notifier.send("Клиент: " + order.getClient() + " | Абонемент: " + order.getMembership()
                + " | Цена: " + order.getPrice() + " тг");
        notifier.send("Способ оплаты: " + strategy.getName());

        PaymentResult result = strategy.pay(order.getPrice()); // Strategy: вызываем, не зная какая именно
        notifier.send(result.getMessage());
        notifier.send(result.isSuccess() ? "Статус: абонемент оплачен\n" : "Статус: оплата не прошла\n");
        return result.isSuccess();
    }

    // Принимает только то, что умеет возвращать деньги (ISP):
    // передать сюда CashPayment не получится — компилятор не даст
    public void refund(Refundable method, double amount) {
        notifier.send(method.refund(amount).getMessage());
    }
}
