package com.example.bankapp.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.bankapp.service.LedgerService;
@RestController
@RequestMapping("/ledger")
public class LedgerController {
    @Autowired
    private LedgerService ledgerService;
    @PostMapping("/prepare")
    public String prepareLedger(@RequestParam Integer accountNo) {
        ledgerService.prepareLedger(accountNo); // Async
        return "Ledger preparation started for: " + accountNo;
    }
}

