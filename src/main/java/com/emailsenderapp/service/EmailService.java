package com.emailsenderapp.service;

import java.io.File;
import java.util.List;

import com.emailsenderapp.helper.Message;

public interface EmailService {

    // Method to send a simple email
    void sendEmail(String to, String subject, String body);

// Overloaded method to send email to multiple recipients
    void sendEmail(String [] to , String subject, String body);

// Method to send an email with HTML content
    void sendHtmlEmail(String to, String subject, String htmlBody);

    // Method to send an email with attachments
    void sendEmailWithAttachment(String to, String subject, String body, File file);

    // New method to send an email with attachment from InputStream
    void sendEmailWithFile(String to , String subject, String body, java.io.InputStream is);

    List<Message> getInboxMessages();

}
