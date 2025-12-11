package com.example.bank.controller;

import com.example.bank.model.Account;
import com.example.bank.service.AccountService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {
    private final AccountService service;

    public AccountController(AccountService service){ this.service = service; }

    @PostMapping
    public ResponseEntity<Account> create(@RequestBody Account acc, Authentication auth){
        // set owner username from auth if available
        if (auth!=null && acc.getUsername()==null) acc.setUsername(auth.getName());
        return ResponseEntity.ok(service.createAccount(acc));
    }

    @GetMapping
    public ResponseEntity<List<Account>> list(Authentication auth){
        if (auth==null) return ResponseEntity.status(401).build();
        return ResponseEntity.ok(service.findByUsername(auth.getName()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Account> get(@PathVariable String id, Authentication auth){
        Account a = service.findById(id);
        if (!a.getUsername().equals(auth.getName())) return ResponseEntity.status(403).build();
        return ResponseEntity.ok(a);
    }

    @PostMapping("/{id}/deposit")
    public ResponseEntity<?> deposit(@PathVariable String id, @RequestBody Map<String,String> body, Authentication auth){
        BigDecimal amount = new BigDecimal(body.get("amount"));
        Account a = service.findById(id);
        if (!a.getUsername().equals(auth.getName())) return ResponseEntity.status(403).build();
        service.deposit(id, amount);
        return ResponseEntity.ok(Map.of("msg","ok"));
    }

    @PostMapping("/{id}/withdraw")
    public ResponseEntity<?> withdraw(@PathVariable String id, @RequestBody Map<String,String> body, Authentication auth){
        BigDecimal amount = new BigDecimal(body.get("amount"));
        Account a = service.findById(id);
        if (!a.getUsername().equals(auth.getName())) return ResponseEntity.status(403).build();
        service.withdraw(id, amount);
        return ResponseEntity.ok(Map.of("msg","ok"));
    }
}
