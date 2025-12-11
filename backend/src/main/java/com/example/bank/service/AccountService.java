package com.example.bank.service;

import com.example.bank.model.Account;
import com.example.bank.model.Transaction;
import com.example.bank.repo.AccountRepository;
import com.example.bank.repo.TransactionRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

@Service
public class AccountService {
    private final AccountRepository accountRepo;
    private final TransactionRepository txRepo;

    public AccountService(AccountRepository accountRepo, TransactionRepository txRepo){
        this.accountRepo = accountRepo;
        this.txRepo = txRepo;
    }

    public Account createAccount(Account acc){ if (acc.getBalance()==null) acc.setBalance(BigDecimal.ZERO); return accountRepo.save(acc); }

    public List<Account> findByUsername(String username){ return accountRepo.findByUsername(username); }

    public Account findById(String id){ return accountRepo.findById(id).orElseThrow(() -> new RuntimeException("Account not found")); }

    public void deposit(String accountId, BigDecimal amount){
        Account acc = findById(accountId);
        acc.setBalance(acc.getBalance().add(amount));
        accountRepo.save(acc);
        txRepo.save(new Transaction(accountId, "DEPOSIT", amount, Instant.now()));
    }

    public void withdraw(String accountId, BigDecimal amount){
        Account acc = findById(accountId);
        if (acc.isFrozen()) throw new RuntimeException("Account frozen");
        if (acc.getBalance().compareTo(amount) < 0) throw new RuntimeException("Insufficient funds");
        acc.setBalance(acc.getBalance().subtract(amount));
        accountRepo.save(acc);
        txRepo.save(new Transaction(accountId, "WITHDRAW", amount, Instant.now()));
    }
}
