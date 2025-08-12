package com.example.bankapp.repository;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.example.bankapp.model.BankAccountMaster;

@Repository
public interface BankAccountRepository extends JpaRepository<BankAccountMaster, Integer> {

    @Query(value = "SELECT * FROM BANKACCOUNTMASTER WHERE ACCOUNT_NO = ?1", nativeQuery = true)
    BankAccountMaster findByAccount(Integer account);
    
    @Query(value = "SELECT * FROM BANKACCOUNTMASTER ", nativeQuery = true)
    List<BankAccountMaster> getAll();


    @Modifying
    @Transactional
    @Query(value = "UPDATE BANKACCOUNTMASTER SET STATUS = ?1 WHERE ACCOUNT_NO = ?2", nativeQuery = true)
    void updateStatus(String status, Integer account);

    @Modifying
    @Transactional
    @Query(value = "DELETE FROM BANKACCOUNTMASTER WHERE ACCOUNT_NO = ?1", nativeQuery = true)
    void deleteAccount(Integer account);
    
    @Query(value = "SELECT * FROM BANKACCOUNTMASTER WHERE email = ?1", nativeQuery = true)
    Optional<BankAccountMaster> findByEmail(String email); 
    
    @Transactional
    @Modifying
    @Query(value = "INSERT INTO BANKACCOUNTMASTER (ACCOUNT_NO, name, email, password, AC_OPEN_DT, status, kyc, city, image) " +
                   "VALUES (:accountNo, :name, :email, :password, :acOpenDt, :status, :kyc, :city, :image)", nativeQuery = true)
    void insertAccount(@Param("accountNo") Integer accountNo,
                       @Param("name") String name,
                       @Param("email") String email,
                       @Param("password") String password,
                       @Param("acOpenDt") LocalDate acOpenDt,
                       @Param("status") String status,
                       @Param("kyc") boolean kyc,
                       @Param("city") String city,
                       @Param("image") byte[] image);
}

	

