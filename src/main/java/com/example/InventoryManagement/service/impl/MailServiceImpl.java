package com.example.InventoryManagement.service.impl;

import com.example.InventoryManagement.core.dto.SendMailRequest;
import com.example.InventoryManagement.service.MailService;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.logging.Logger;

@Service
public class MailServiceImpl  implements MailService {
//    private static final Logger logger = LoggerFactory.getLogger(MailServiceImpl.class);

    @Value("khanaldeepak174@gmail.com")
    private String sender;

    @Autowired
    private JavaMailSender mailSender;

    @Async
    @Override
    public void sendMail(SendMailRequest sendMailRequest) {
        MimeMessage mimeMessage = mailSender.createMimeMessage();
        try{
            MimeMessageHelper mimeMessageHelper = new MimeMessageHelper(mimeMessage,true,"UTF-8");
            mimeMessageHelper.setFrom(sender);
            mimeMessageHelper.setTo(sendMailRequest.getRecipient());
            mimeMessageHelper.setSubject(sendMailRequest.getSubject());
            mimeMessageHelper.setText(sendMailRequest.getMessage(),true);
            mailSender.send(mimeMessage);
        } catch (RuntimeException | MessagingException e) {
            throw new RuntimeException(e);
        }
    }
}
