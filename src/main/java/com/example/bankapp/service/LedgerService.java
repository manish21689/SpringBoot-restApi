package com.example.bankapp.service;



import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class LedgerService {

    @Async("taskExecutor")
    public void prepareLedger(Integer accountNo) {
        System.out.println("Processing ledger for: " + accountNo + " - " + Thread.currentThread().getName());
        // Simulate heavy processing
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println("Finished processing for: " + accountNo);
    }
}
