package com.example.bankapp.controller;

import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.bankapp.model.BankAccountMaster;
import com.example.bankapp.service.BankService;

@RestController
@RequestMapping("/api")
public class BankController {

    @Autowired
    private BankService bankService;

    
    @GetMapping("/account")
    public ResponseEntity<?> getALL() {
        return ResponseEntity.ok(bankService.getAll());
    }
    
    @GetMapping("/account/{id}")
    public ResponseEntity<?> getAccount(@PathVariable Integer id) {
        return ResponseEntity.ok(bankService.getAccount(id));
    }

    @PutMapping("/account/status/{id}")
    public ResponseEntity<?> updateStatus(@PathVariable Integer id, @RequestParam String status) {
        bankService.updateAccountStatus(status, id);
        return ResponseEntity.ok("Updated");
    }

    @DeleteMapping("/account/{id}")
    public ResponseEntity<?> deleteAccount(@PathVariable Integer id) {
        bankService.deleteAccount(id);
        return ResponseEntity.ok("Deleted");
    }
    
    @PostMapping("/account")
    public ResponseEntity<String> createAccount(@RequestParam Integer accountNo,
                                                @RequestParam String name,
                                                @RequestParam String email,
                                                @RequestParam String password,
                                                @RequestParam String status,
                                                @RequestParam boolean kyc,
                                                @RequestParam String city,
                                                @RequestParam LocalDate acOpenDt) { // Accept acOpenDt as a String
        try {
           
             bankService.createAccount(accountNo, name, email, password, acOpenDt, status, kyc, city, null);
             
             

            return ResponseEntity.ok("Account Created");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Failed to create account");
        }
    }
   


   
}

