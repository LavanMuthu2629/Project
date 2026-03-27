package com.example.bank.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.bank.entity.Account;
import com.example.bank.entity.User;

public interface AccountRepository extends JpaRepository<Account, Long> {
    Account findByUser(User user);
}
