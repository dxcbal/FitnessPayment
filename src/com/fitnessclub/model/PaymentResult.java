package com.fitnessclub.model;

// Результат оплаты: прошла или нет + текст для пользователя.
// Стратегии только решают и возвращают результат, а печатает его Notifier (SRP).
public final class PaymentResult {
    private final boolean success;
    private final String message;

    private PaymentResult(boolean success, String message) {
        this.success = success;
        this.message = message;
    }

    public static PaymentResult ok(String message) {
        return new PaymentResult(true, message);
    }

    public static PaymentResult fail(String message) {
        return new PaymentResult(false, message);
    }

    public boolean isSuccess() { return success; }
    public String getMessage() { return message; }
}
