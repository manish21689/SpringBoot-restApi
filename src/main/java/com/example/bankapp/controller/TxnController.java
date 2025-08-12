package com.example.bankapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.bankapp.model.TransactionMaster;
import com.example.bankapp.repository.TransactionRepository;
import com.example.bankapp.service.TxnService;

@RestController
@RequestMapping("/api/transactions")
public class TxnController {

    @Autowired
    private TxnService txnService;
    @Autowired
    private TransactionRepository tRepo;

    @PostMapping("/save")
    public ResponseEntity<String> saveTransaction(@RequestBody List<TransactionMaster> txns) {
        try {
            for (TransactionMaster txn : txns) {
                txnService.saveTxn(txn);
            }
            return ResponseEntity.ok("Transactions saved successfully");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Failed to save transactions");
        }
    }

    @GetMapping("/by-account/{account}")
    public ResponseEntity<List<TransactionMaster>> getTransactionsByAccount(@PathVariable Integer account) {
        try {
            List<TransactionMaster> txns = tRepo.findByAccount(account);
            return ResponseEntity.ok(txns);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/summary/{account}")
    public ResponseEntity<List<Object[]>> getAccountSummary(@PathVariable Integer account) {
        try {
            List<Object[]> summary = tRepo.getAccountSummary(account);
            return ResponseEntity.ok(summary);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}
