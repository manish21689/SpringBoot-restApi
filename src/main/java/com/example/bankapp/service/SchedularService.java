package com.example.bankapp.service;




import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class SchedularService {

    @Autowired
    private LedgerService ledgerService;

    // Runs every minute (cron: sec min hour day month weekday)
    @Scheduled(cron = "0 * * * * *")
    public void runLedgerAsyncTask() {
        ledgerService.prepareLedger(1234567890);
    }
}

