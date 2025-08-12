package com.example.bankapp.service;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.bankapp.model.BankAccountMaster;
import com.example.bankapp.model.TransactionMaster;
import com.example.bankapp.repository.BankAccountRepository;
import com.example.bankapp.repository.TransactionRepository;

@Service
public class BankService {

    @Autowired
    private BankAccountRepository accountRepo;

    @Autowired
    private TransactionRepository transactionRepo;

    @Cacheable(value = "accountCache", key = "#accountNo")
    public BankAccountMaster getAccount(Integer accountNo) {
        return accountRepo.findByAccount(accountNo);
    }

    @Transactional
    public void updateAccountStatus(String status, Integer accountNo) {
        accountRepo.updateStatus(status, accountNo);
    }
    
    @Cacheable(value = "accountCache")
    public List<BankAccountMaster> getAll() {
        System.out.println("Fetching from DATABASE...");
        return accountRepo.getAll();
    }

    @Transactional
    public void deleteAccount(Integer accountNo) {
        accountRepo.deleteAccount(accountNo);
    }

    @Transactional
    public void createAccount(Integer accountNo, String name, String email, String password,
    		LocalDate acOpenDt, String status, boolean kyc, String city, byte[] image) {
    	accountRepo.insertAccount(accountNo, name, email, password, acOpenDt, status, kyc, city, image);
}

    
}

