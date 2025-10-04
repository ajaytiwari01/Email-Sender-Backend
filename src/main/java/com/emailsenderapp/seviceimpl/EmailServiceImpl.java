package com.emailsenderapp.seviceimpl;
import io.github.cdimascio.dotenv.Dotenv;

import java.util.*;

import java.io.File;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.security.NoSuchProviderException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.FileSystemResource;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import com.emailsenderapp.helper.Message;
import com.emailsenderapp.service.EmailService;

import jakarta.mail.Folder;
import jakarta.mail.MessagingException;
import jakarta.mail.Session;
import jakarta.mail.Store;
import jakarta.mail.internet.MimeMessage;

@Service
public class EmailServiceImpl implements EmailService {
     Dotenv dotenv = Dotenv.load();
    String from = dotenv.get("from");

    @Autowired
    private JavaMailSender mailSender;

    private Logger logger = LoggerFactory.getLogger(EmailServiceImpl.class);

    @Override
    public void sendEmail(String to, String subject, String body) {
        // Implementation for sending a simple email

        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject(subject);
        message.setText(body);
        message.setFrom(from);
        mailSender.send(message);
        logger.info("Email has been Sent...");
    }

    @Override
    public void sendEmail(String[] to, String subject, String body) {
        // Implementation for sending email to multiple recipients
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject(subject);
        message.setText(body);
        message.setFrom(from);
        mailSender.send(message);
        logger.info("Email has been Sent...");
    }

    @Override
    public void sendHtmlEmail(String to, String subject, String htmlBody) {
        // Implementation for sending an email with HTML content
        MimeMessage message = mailSender.createMimeMessage();

        try {
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "utf-8");
            helper.setTo(to);
            helper.setSubject(subject);
            helper.setText(htmlBody, true);
            helper.setFrom(from);
            mailSender.send(message);
            logger.info("HTML Email has been Sent...");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void sendEmailWithAttachment(String to, String subject, String body, java.io.File file) {
        // Implementation for sending an email with attachments
        MimeMessage message = mailSender.createMimeMessage();
        try {
            MimeMessageHelper helper = new MimeMessageHelper(message, true);
            helper.setTo(to);
            helper.setSubject(subject);
            helper.setText(body);
            helper.setFrom(from);
            FileSystemResource fileResource = new FileSystemResource(file);

            helper.addAttachment(fileResource.getFilename(), file);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        mailSender.send(message);
        logger.info("Email with Attachment has been Sent...");
    }

    @Override
    public void sendEmailWithFile(String to, String subject, String body, InputStream is) {
        // Implementation for sending an email with attachments
        MimeMessage message = mailSender.createMimeMessage();
        try {
            MimeMessageHelper helper = new MimeMessageHelper(message, true);
            helper.setTo(to);
            helper.setSubject(subject);
            helper.setText(body, true);
            helper.setFrom(from);
            File file = new File("src/main/resources/static/Ajay Tiwari Photo.jpeg");
            Files.copy(is, file.toPath(), StandardCopyOption.REPLACE_EXISTING);
            FileSystemResource fileResource = new FileSystemResource(file);

            helper.addAttachment(fileResource.getFilename(), file);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        mailSender.send(message);
        logger.info("Email with Attachment has been Sent...");
    }

    @Value("${mail.store.protocol}")
    String protocol;

    @Value("${mail.imaps.host}")
    String host;

    @Value("${mail.imaps.port}")
    String port;

    @Value("${spring.mail.username}")
    String username;

    @Value("${spring.mail.password}")
    String password;

    @Override
    public List<Message> getInboxMessages() {
        // Implementation for retrieving all messages

        Properties configuration = new Properties();
        // configuration.setProperty("","value");
        configuration.setProperty("mail.store.protocol",protocol);
        configuration.setProperty("mail.imaps.host", host);
        configuration.setProperty("mail.imaps.port", port);
        List<String> files = new ArrayList<>();

        Session session = Session.getDefaultInstance(configuration);

        try {

            Store store = session.getStore();

            store.connect(username, password);

            Folder inbox = store.getFolder("INBOX");
            inbox.open(Folder.READ_ONLY);

            jakarta.mail.Message[] messages = inbox.getMessages();

            List<Message> list = new java.util.ArrayList<>();

            for (jakarta.mail.Message message : messages) {

                String content = getContentFromEmailMessage(message);
                List<String> attachments = getAttachmentsFromEmailMessage(message);

                list.add(Message.builder().subject(message.getSubject()).content(content).files(files).build());

            }
            return list;

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

    private List<String> getAttachmentsFromEmailMessage(jakarta.mail.Message message)throws Exception{
      
          List<String> files=new ArrayList<>();
          if(message.isMimeType("multipart/*")){
            try {
                jakarta.mail.Multipart multipart=(jakarta.mail.Multipart) message.getContent();
                
                for(int i=0;i<multipart.getCount();i++){
                    jakarta.mail.BodyPart bodyPart=multipart.getBodyPart(i);
                    String disposition=bodyPart.getDisposition();
                    if(disposition!=null && (disposition.equalsIgnoreCase(jakarta.mail.Part.ATTACHMENT))){
                        File file =new File("src/main/resources/static/"+bodyPart.getFileName());
                       
                        // SAVED THE FILE
                        Files.copy(bodyPart.getInputStream(), file.toPath(), StandardCopyOption.REPLACE_EXISTING);
                        files.add(file.getAbsolutePath());
                        return files;
                    
                    }
                }
            
              
            } catch (Exception e) {
                e.printStackTrace();
                return files;
            }
        

    }
     return files;
}

    private String getContentFromEmailMessage(jakarta.mail.Message message) throws Exception {

        if (message.isMimeType("text/plain") || message.isMimeType("text/html")) {

            return message.getContent().toString();

        } else if (message.isMimeType("multipart/*")) {
            try {
                jakarta.mail.Multipart multipart = (jakarta.mail.Multipart) message.getContent();
                StringBuilder result = new StringBuilder();
                for (int i = 0; i < multipart.getCount(); i++) {
                    jakarta.mail.BodyPart bodyPart = multipart.getBodyPart(i);
                    if (bodyPart.isMimeType("text/plain")) {
                        result.append(bodyPart.getContent());
                        break;
                    } else if (bodyPart.isMimeType("text/html")) {
                      return(String) bodyPart.getContent();
                       
                    }
                }
                return result.toString();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        return null;
    }

}
