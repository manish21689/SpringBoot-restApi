package com.example.bankapp.model;

import java.time.LocalDate;
import java.util.Date;

import jakarta.persistence.*;

@Entity
@Table(name = "TRANSACTIONMASTER")
public class TransactionMaster {
    @Id
    
    
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "txn_seq_gen")
    @SequenceGenerator(name = "txn_seq_gen", sequenceName = "bank_seq", allocationSize = 1)
    private Long txnid;
    private Integer account;
    private Double drAmount;
    private Double crAmount;
    private Double balance;
    @Column(name = "TXN_DATE")
    private LocalDate txnDate;
	public Integer getAccount() {
		return account;
	}
	public void setAccount(Integer account) {
		this.account = account;
	}
	public Double getDrAmount() {
		return drAmount;
	}
	public void setDrAmount(Double drAmount) {
		this.drAmount = drAmount;
	}
	public Double getCrAmount() {
		return crAmount;
	}
	public void setCrAmount(Double crAmount) {
		this.crAmount = crAmount;
	}
	public Double getBalance() {
		return balance;
	}
	public void setBalance(Double balance) {
		this.balance = balance;
	}
	public LocalDate getTxnDate() {
		return txnDate;
	}
	public void setTxnDate(LocalDate txnDate) {
		this.txnDate = txnDate;
	}
	public TransactionMaster(Integer account, Double drAmount, Double crAmount, Double balance, LocalDate txnDate) {
		super();
		this.account = account;
		this.drAmount = drAmount;
		this.crAmount = crAmount;
		this.balance = balance;
		this.txnDate = txnDate;
	}
	public TransactionMaster() {
		super();
		// TODO Auto-generated constructor stub
	}
    
    
}
