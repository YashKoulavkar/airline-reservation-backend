package com.example.airline.service;

public interface SmsService {
    void sendSms(String toPhoneNumber, String messageBody);
}
