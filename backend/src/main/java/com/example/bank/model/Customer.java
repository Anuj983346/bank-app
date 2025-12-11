package com.example.bank.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "customers")
public class Customer {
    @Id private String id;
    private String username; // link to User.username
    private String name;
    private String email;

    public Customer() {}
    public Customer(String username, String name, String email){ this.username = username; this.name = name; this.email = email; }

    public String getId(){ return id; }
    public void setId(String id){ this.id = id; }
    public String getUsername(){ return username; }
    public void setUsername(String username){ this.username = username; }
    public String getName(){ return name; }
    public void setName(String name){ this.name = name; }
    public String getEmail(){ return email; }
    public void setEmail(String email){ this.email = email; }
}
