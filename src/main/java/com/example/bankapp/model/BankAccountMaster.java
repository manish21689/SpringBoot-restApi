package com.example.bankapp.model;


import java.io.Serializable;
import java.time.LocalDate;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;

@Entity
@Table(name = "BANKACCOUNTMASTER")
//public class BankAccountMaster implements Serializable{
	public class BankAccountMaster {
	
	@Id
    @Column(name = "ACCOUNT_NO") 
    private Integer accountNo;
    private String name;
    private String email;
    private String password;
    @Column(name = "AC_OPEN_DT") 
    private LocalDate acOpenDt;
    private String status;
    private boolean kyc = true;
    private String city;
    @Lob
    @Column(name = "image", columnDefinition = "BLOB") // Optional: specify column type explicitly
    private byte[] image=null;
    
    
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public byte[] getImage() {
		return image;
	}
	public void setImage(byte[] image) {
		this.image = image;
	}
	public Integer getAccountNo() {
		return accountNo;
	}
	public void setAccountNo(Integer accountNo) {
		this.accountNo = accountNo;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public LocalDate getAcOpenDt() {
		return acOpenDt;
	}
	public void setAcOpenDt(LocalDate acOpenDt) {
		this.acOpenDt = acOpenDt;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public boolean isKyc() {
		return kyc;
	}
	public void setKyc(boolean kyc) {
		this.kyc = kyc;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	
	public BankAccountMaster() {
		super();
		
	}
	public BankAccountMaster(Integer accountNo, String name, String email, String password, LocalDate acOpenDt,
			String status, boolean kyc, String city) {
		this.accountNo = accountNo;
		this.name = name;
		this.email = email;
		this.password = password;
		this.acOpenDt = acOpenDt;
		this.status = status;
		this.kyc = kyc;
		this.city = city;
	}
	
    
}

