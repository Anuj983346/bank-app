package com.example.bank.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;

@Document(collection = "accounts")
public class Account {
    @Id private String id;
    private String username; // owner username
    private String accountType;
    private BigDecimal balance = BigDecimal.ZERO;
    private boolean frozen = false;

    public Account() {}
    public Account(String username, String accountType, BigDecimal balance){ this.username = username; this.accountType = accountType; this.balance = balance; }

    public String getId(){ return id; }
    public void setId(String id){ this.id = id; }
    public String getUsername(){ return username; }
    public void setUsername(String username){ this.username = username; }
    public String getAccountType(){ return accountType; }
    public void setAccountType(String accountType){ this.accountType = accountType; }
    public BigDecimal getBalance(){ return balance; }
    public void setBalance(BigDecimal balance){ this.balance = balance; }
    public boolean isFrozen(){ return frozen; }
    public void setFrozen(boolean frozen){ this.frozen = frozen; }
}
