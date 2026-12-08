package com.fitnessclub.service;

// Вывод сообщений в консоль
public class ConsoleNotifier implements Notifier {
    @Override
    public void send(String message) {
        System.out.println(message);
    }
}
