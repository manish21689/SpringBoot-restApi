package com.example.bankapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import com.example.bankapp.model.TransactionMaster;
import com.example.bankapp.repository.TransactionRepository;

@Service
public class TxnService {
	@Autowired
	private TransactionRepository txnRepo;
	public void saveTxn(TransactionMaster txn) {
		try {
			txnRepo.save(txn);
		} catch (Exception e) {

		}

	}

}
