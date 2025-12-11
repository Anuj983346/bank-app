package com.example.bank.repo;

import com.example.bank.model.Account;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface AccountRepository extends MongoRepository<Account, String> {
    List<Account> findByUsername(String username);
}
