package com.example.InventoryManagement.core.dto;

import com.example.InventoryManagement.entity.Suppliers;
import com.example.InventoryManagement.service.MailService;
import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

@Service
public class EmailTemplateServiceImp implements EmailTemplateService {
    @Autowired
    private TemplateEngine templateEngine;

    @Autowired
    private MailService mailService;

    @Override
    public void sendWelcomeMail(Suppliers suppliers) {
        Context context = new Context();
        context.setVariable("fullName",suppliers.getFullName());
        context.setVariable("email", suppliers.getEmail());
        String message = templateEngine.process("email/welcome-email", context);

        SendMailRequest sendMailRequest = new SendMailRequest();
        sendMailRequest.setRecipient(suppliers.getEmail());
        sendMailRequest.setSubject("Account created");
        sendMailRequest.setMessage(message);
        mailService.sendMail(sendMailRequest);
    }

}
