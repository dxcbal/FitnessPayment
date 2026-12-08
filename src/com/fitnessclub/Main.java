package com.fitnessclub;

import com.fitnessclub.factory.PaymentFactory;
import com.fitnessclub.model.Order;
import com.fitnessclub.payment.CardPayment;
import com.fitnessclub.payment.CashPayment;
import com.fitnessclub.payment.KaspiPayment;
import com.fitnessclub.payment.Refundable;
import com.fitnessclub.service.CheckoutService;
import com.fitnessclub.service.ConsoleNotifier;

import java.util.ArrayList;
import java.util.List;

// Точка входа. Здесь создаются конкретные классы и передаются в сервис (DIP).
public class Main {
    public static void main(String[] args) {
        System.out.println("Калимуллиев Султан Курмангалиевич, группа 24.250");
        System.out.println("Вариант 6. Strategy + OCP + DIP (+ все принципы SOLID)");
        System.out.println();

        CheckoutService checkout = new CheckoutService(new ConsoleNotifier());

        // Фабрика способов оплаты (Factory). Новый способ = одна строка register
        PaymentFactory factory = new PaymentFactory();
        factory.register("Банковская карта", CardPayment::new);
        factory.register("Kaspi", KaspiPayment::new);
        factory.register("Наличные", cash -> new CashPayment(Double.parseDouble(cash)));

        // 1. Один заказ, разные способы оплаты (Strategy)
        Order order1 = new Order("Алия", "Безлимит на 1 месяц", 15000);
        order1.setPaymentStrategy(new CardPayment("4400123456781234"));
        checkout.checkout(order1);

        Order order2 = new Order("Данияр", "12 посещений", 12000);
        order2.setPaymentStrategy(new KaspiPayment("+7 701 123 45 67"));
        checkout.checkout(order2);

        Order order3 = new Order("Ерлан", "Разовое посещение", 2500);
        order3.setPaymentStrategy(new CashPayment(5000));
        checkout.checkout(order3);

        // 2. Не хватило наличных — меняем стратегию на Kaspi прямо во время работы
        Order order4 = new Order("Мадина", "Безлимит на 3 месяца", 40000);
        order4.setPaymentStrategy(new CashPayment(30000));
        if (!checkout.checkout(order4)) {
            order4.setPaymentStrategy(new KaspiPayment("+7 777 765 43 21"));
            checkout.checkout(order4);
        }

        // 3. Стратегия, созданная фабрикой по названию (как будто клиент выбрал в меню)
        Order order5 = new Order("Асель", "Персональная тренировка", 8000);
        order5.setPaymentStrategy(factory.create("Наличные", "10000"));
        checkout.checkout(order5);

        // 4. Возврат денег — только для способов, которые это умеют (ISP)
        System.out.println("Возвраты:");
        List<Refundable> refundable = new ArrayList<>();
        refundable.add(new CardPayment("4400123456781234"));
        refundable.add(new KaspiPayment("+7 701 123 45 67"));
        // refundable.add(new CashPayment(1000)); // ошибка компиляции: наличные не Refundable
        for (Refundable r : refundable) {
            checkout.refund(r, 5000);
        }
        System.out.println();

        // 5. Все способы оплаты из фабрики
        System.out.println("Доступные способы оплаты:");
        for (String name : factory.getAvailable()) {
            System.out.println("- " + name);
        }
    }
}
