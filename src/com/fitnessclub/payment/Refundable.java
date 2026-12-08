package com.fitnessclub.payment;

import com.fitnessclub.model.PaymentResult;

// ISP: возврат денег вынесен в отдельный маленький интерфейс.
// Его реализуют только те способы, которые умеют возвращать деньги (карта, Kaspi).
// Наличные его не реализуют — и не обязаны писать пустой метод refund().
public interface Refundable {
    PaymentResult refund(double amount);
}
