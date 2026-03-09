package com.example.smarthire.services;

import com.twilio.Twilio;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;

public class SmsService {

    private static final String ACCOUNT_SID  = "ACa0f17a211d13d9d2c2dcdf21eafdf6db";
    private static final String AUTH_TOKEN   = "98415913f4c1078227c822718d59ca90";
    private static final String FROM_NUMBER  = "+16812926760";

    static {
        Twilio.init(ACCOUNT_SID, AUTH_TOKEN);
    }

    /**
     * Sends an OTP code via SMS to the given phone number.
     * Phone number must be in international format e.g. +21612345678
     */
    public void sendOtp(String toPhoneNumber, String otpCode) {
        String messageBody =
                "Your SmartHire password reset code is: " + otpCode + "\n" +
                        "This code expires in 10 minutes.\n" +
                        "If you did not request this, please ignore this message.";

        Message message = Message.creator(
                new PhoneNumber(toPhoneNumber),
                new PhoneNumber(FROM_NUMBER),
                messageBody
        ).create();

        System.out.println("SMS sent. SID: " + message.getSid());
    }
}