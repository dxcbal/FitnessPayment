package com.fitnessclub.service;

// Куда выводить сообщения. Сейчас — в консоль, завтра можно в SMS или окно,
// и CheckoutService менять не придётся (DIP + OCP)
public interface Notifier {
    void send(String message);
}
