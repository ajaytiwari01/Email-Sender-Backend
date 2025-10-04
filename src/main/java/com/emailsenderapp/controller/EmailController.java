package com.emailsenderapp.controller;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.emailsenderapp.helper.CustomResponse;
import com.emailsenderapp.pojo.EmailRequest;
import com.emailsenderapp.service.EmailService;

@RestController
@CrossOrigin("*")
@RequestMapping("/api")
public class EmailController {

      @Autowired
    private EmailService emailService;



    @PostMapping("/send")
    public ResponseEntity <CustomResponse> sendEmail( @RequestBody EmailRequest request) {
        
        emailService.sendHtmlEmail(request.getTo(), request.getSubject(), request.getBody());
        return ResponseEntity.ok(
            CustomResponse.builder().message("Email sent successfully").
            httpStatus(HttpStatus.OK).success(true).build()
        );

    }

    @PostMapping("/send-with-attachment")
    public ResponseEntity <CustomResponse> sendEmailWithAttachment( @RequestPart EmailRequest request, @RequestPart MultipartFile file) throws IOException {
        
         
        
        emailService.sendEmailWithFile(request.getTo(), request.getSubject(), request.getBody(), file.getInputStream());
        return ResponseEntity.ok(
            CustomResponse.builder().message("Email with attachment sent successfully").
            httpStatus(HttpStatus.OK).success(true).build()
        );

    }

}
