package com.example.bankapp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.bankapp.model.TransactionMaster;

@Repository
public interface TransactionRepository extends JpaRepository<TransactionMaster, Integer> {

    @Query(value = "SELECT * FROM TRANSACTIONMASTER WHERE ACCOUNT = ?1", nativeQuery = true)
    List<TransactionMaster> findByAccount(Integer account);

    @Query(value = """
        SELECT b.NAME, b.STATUS, b.AC_OPEN_DT,
        SUM(t.CR_AMOUNT) AS TOTAL_CREDIT, 
        SUM(t.DR_AMOUNT) AS TOTAL_DEBIT
        FROM TRANSACTIONMASTER t
        INNER JOIN BANKACCOUNTMASTER b ON t.ACCOUNT = b.ACCOUNT_NO
        WHERE t.ACCOUNT = ?1
        GROUP BY b.NAME, b.STATUS, b.AC_OPEN_DT
        """, nativeQuery = true)
    List<Object[]> getAccountSummary(Integer account);
    
    
}

