package com.emailsenderapp;


import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.emailsenderapp.helper.Message;
import com.emailsenderapp.service.EmailService;



@SpringBootTest
public class EmailSenderTest {
 
         @Autowired
         private EmailService emailService;

    @Test
    void emailSendTest() {
        
        System.out.println("Email send test");
        emailService.sendEmail("tiwarisumit0107@gmail.com","Test Email From Springboot","This is a test email from Spring Boot application for testing.");
    }
  
    @Test
    void htmlEmailSendTest() {
        
        System.out.println("HTML Email send test");
        String htmlBody = "<h1>This is a test HTML email</h1><p>Sent from Spring Boot application.</p>";
        emailService.sendHtmlEmail("tiwarisumit0107@gmail.com","Test HTML Email From Springboot",htmlBody);

}

    @Test
    void emailWithAttachmentSendTest() {
        
        System.out.println("Email with attachment send test");
        File  file = new File("D:\\AJAY INFO\\Ajay Kumar Tiwari Bonafide Certificate.pdf");
        emailService.sendEmailWithAttachment("tiwarisumit0107@gmail.com",
        "Test Email With Attachment From Springboot",
        "This is a test email with attachment from Spring Boot application.",file);
    }


  @Test
    void emailWithFileSendTest() {
        
        System.out.println("Email with attachment send test");
        File  file = new File("D:\\AJAY INFO\\Ajay Tiwari Photo.jpeg");
        try {
            InputStream is = new FileInputStream(file);
            emailService.sendEmailWithFile("tiwarisumit0107@gmail.com",
            "Test Email With Attachment From Springboot",
            "This is a test email with attachment from Spring Boot application.",is);
        } 
        catch (Exception e){
             e.printStackTrace();
     }  

    }


    // receiving email

    @Test
    void getInbox(){
        List<Message> inboxMessages= emailService.getInboxMessages();
        inboxMessages.forEach(msg -> {
            System.out.println("Subject: " + msg.getSubject());
            System.out.println("Content: " + msg.getContent());
            System.out.println("Files: " + msg.getFiles());
            System.out.println("---------------------------");
        });
    }



   








}   


