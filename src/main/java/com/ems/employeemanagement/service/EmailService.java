package com.ems.employeemanagement.service;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private final JavaMailSender mailSender;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void sendWelcomeEmail(String toEmail, String name) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom("noreply@ems.com");
            message.setTo(toEmail);
            message.setSubject("Welcome to EMS");
            message.setText("Dear " + name + ",\n\nWelcome to the Employee Management System!");
            mailSender.send(message);
        } catch (Exception e) {
            // Log error, but don't fail transaction
            System.err.println("Failed to send email: " + e.getMessage());
        }
    }
}
