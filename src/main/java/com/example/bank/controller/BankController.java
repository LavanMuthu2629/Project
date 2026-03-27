package com.example.bank.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.bank.repository.*;
import com.example.bank.entity.*;
import com.example.bank.security.JwtUtil;

@RestController
@RequestMapping("/bank")
public class BankController {

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private AccountRepository accountRepo;

    @Autowired
    private JwtUtil jwtUtil;

    @GetMapping("/balance")
    public double getBalance(@RequestHeader("Authorization") String token) {

        token = token.substring(7);
        String username = jwtUtil.extractUsername(token);

        User user = userRepo.findByUsername(username);
        Account acc = accountRepo.findByUser(user);

        return acc.getBalance();
    }
}
