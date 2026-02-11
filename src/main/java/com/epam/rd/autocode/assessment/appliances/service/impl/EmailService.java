package com.epam.rd.autocode.assessment.appliances.service.impl;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private final JavaMailSender mailSender;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void sendOrderDeletedEmail(String toEmail, Long orderId) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(toEmail);
        message.setSubject("Your order #" + orderId + " was deleted");
        message.setText("Dear client,\n\nYour order with ID " + orderId + " was deleted by our employee. If you have any questions, please contact support.\n\nBest regards,\nYour Company");
        mailSender.send(message);
    }
}
