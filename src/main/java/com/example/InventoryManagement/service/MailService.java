package com.example.InventoryManagement.service;

import com.example.InventoryManagement.core.dto.SendMailRequest;
import org.springframework.stereotype.Service;

@Service
public interface MailService {
    public void sendMail(SendMailRequest sendMailRequest);
}
