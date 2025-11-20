package com.example.InventoryManagement.core.util;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class CronScheduler {
    @Scheduled(cron = "0 */5 * * * *")
    public void printMessage() {
        System.out.println("CronScheduler is running"+ LocalDateTime.now());
    }
}
