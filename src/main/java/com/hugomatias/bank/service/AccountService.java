package com.hugomatias.bank.service;

import com.hugomatias.bank.entity.Account;
import com.hugomatias.bank.repository.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class AccountService {
    @Autowired
    AccountRepository accountRepository;

    public Account addAccount(Account account){
        accountRepository.save(account);
        return account;
    }

    public List<Account> getAccounts(){
        return accountRepository.findAll();
    }

    public Account getById(Long id){
        return accountRepository.findById(id).get();
    }

    public Account deposit(BigDecimal amount, Long id){
        Account account =accountRepository.findById(id).orElse(null);
        account.setBalance(account.getBalance().add(amount));
        return accountRepository.save(account);
    }

    public Account withdrawal(BigDecimal amount, Long id){
        Account account =accountRepository.findById(id).orElse(null);
        account.setBalance(account.getBalance().subtract(amount));
        return accountRepository.save(account);
    }

}
