package com.example.InventoryManagement.core.dto;

import com.example.InventoryManagement.entity.Suppliers;

public interface EmailTemplateService {
    public void sendWelcomeMail(Suppliers suppliers);
}
