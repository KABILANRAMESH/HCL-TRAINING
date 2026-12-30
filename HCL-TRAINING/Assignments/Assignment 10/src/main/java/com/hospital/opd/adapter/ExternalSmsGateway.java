package com.hospital.opd.adapter;

// Simulates a third-party SMS library with its own method signature.
public class ExternalSmsGateway {
    public void sendSmsMessage(String mobileNumber, String text) {
        System.out.println("External SMS gateway -> " + mobileNumber + ": " + text);
    }
}
