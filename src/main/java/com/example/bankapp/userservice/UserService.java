package com.example.bankapp.userservice;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

import com.example.bankapp.model.BankAccountMaster;
import com.example.bankapp.repository.BankAccountRepository;

@Service
public class UserService implements UserDetailsService {

    @Autowired
    private BankAccountRepository bankRepo; 
    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        BankAccountMaster bankmast = bankRepo.findByEmail(email).orElseThrow(() -> new UsernameNotFoundException("User not found"));
        return new org.springframework.security.core.userdetails.User(
        		bankmast.getEmail(), bankmast.getPassword(), new ArrayList<>());
    }
}
