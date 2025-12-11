package com.example.bank.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.time.Instant;

@Document(collection = "transactions")
public class Transaction {
    @Id private String id;
    private String accountId;
    private String type;
    private BigDecimal amount;
    private Instant timestamp;
    private String toAccountId;

    public Transaction() {}
    public Transaction(String accountId, String type, java.math.BigDecimal amount, Instant timestamp){
        this.accountId = accountId; this.type = type; this.amount = amount; this.timestamp = timestamp;
    }

    public String getId(){ return id; }
    public void setId(String id){ this.id = id; }
    public String getAccountId(){ return accountId; }
    public void setAccountId(String accountId){ this.accountId = accountId; }
    public String getType(){ return type; }
    public void setType(String type){ this.type = type; }
    public java.math.BigDecimal getAmount(){ return amount; }
    public void setAmount(java.math.BigDecimal amount){ this.amount = amount; }
    public Instant getTimestamp(){ return timestamp; }
    public void setTimestamp(Instant timestamp){ this.timestamp = timestamp; }
    public String getToAccountId(){ return toAccountId; }
    public void setToAccountId(String toAccountId){ this.toAccountId = toAccountId; }
}
