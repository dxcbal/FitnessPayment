package com.fitnessclub.factory;

import com.fitnessclub.payment.PaymentStrategy;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

// Паттерн Factory: создаёт нужную стратегию оплаты по её названию.
// OCP: новый способ оплаты подключается одной строкой register(...),
// сам класс PaymentFactory при этом не меняется.
public class PaymentFactory {
    private final Map<String, Function<String, PaymentStrategy>> creators = new LinkedHashMap<>();

    public void register(String name, Function<String, PaymentStrategy> creator) {
        creators.put(name, creator);
    }

    // data — номер карты, телефон или сумма наличных (зависит от способа)
    public PaymentStrategy create(String name, String data) {
        Function<String, PaymentStrategy> creator = creators.get(name);
        if (creator == null) {
            throw new IllegalArgumentException("Неизвестный способ оплаты: " + name);
        }
        return creator.apply(data);
    }

    public List<String> getAvailable() {
        return new ArrayList<>(creators.keySet());
    }
}
