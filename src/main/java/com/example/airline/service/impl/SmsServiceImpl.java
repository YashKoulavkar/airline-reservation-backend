package com.example.airline.service.impl;

import com.example.airline.service.SmsService;
import com.twilio.Twilio;
import com.twilio.rest.api.v2010.account.Message; // CORRECT: Twilio Message
import com.twilio.type.PhoneNumber; // CORRECT: Twilio Phone Number type
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value; // CORRECT: Spring Value annotation
import org.springframework.stereotype.Service; // Added missing Service annotation

@Service // Tells Spring Boot to manage this class as a bean
public class SmsServiceImpl implements SmsService {

    @Value("${twilio.account.sid}")
    private String accountSid;

    @Value("${twilio.auth.token}")
    private String authToken;

    @Value("${twilio.phone.number}")
    private String phoneNumber; // Cleaned up name to match variable usage

    @PostConstruct
    public void initTwilio() {
        // Initializes Twilio client once when application context starts up
        Twilio.init(accountSid, authToken);
    }

    @Override
    public void sendSms(String toPhoneNumber, String messageBody) {
        try {
            Message.creator(
                    new PhoneNumber(toPhoneNumber),  // Recipient's phone number
                    new PhoneNumber(phoneNumber),    // Your Twilio number (Fixed variable name)
                    messageBody
            ).create();
            System.out.println("SMS sent successfully to: " + toPhoneNumber);
        } catch (Exception e) {
            // Log the error but don't crash the app if SMS dispatch fails
            System.err.println("Failed to send SMS notification: " + e.getMessage());
        }
    }
}