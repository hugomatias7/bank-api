package com.hugomatias.bank.service;

import com.hugomatias.bank.entity.Account;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class AccountService {
    List<Account> accounts = new ArrayList<>();

    public Account addAccount(Account account){
        accounts.add(account);
        return account;
    }

    public List<Account> getAccounts(){
        return accounts;
    }

    public Account getById(Long id){
       Account account = getAccounts().stream().filter(ac -> ac.getId().equals(id)).findFirst().orElse(null);
       return account;
    }

    public Account deposit(BigDecimal amount, Long id){
        Account account = getAccounts().stream().filter(ac -> ac.getId().equals(id)).findFirst().orElse(null);
        if (account != null){
           account.setBalance(account.getBalance().add(amount));
           return account;
        }
        return null;
    }

    public Account withdrawal(BigDecimal amount, Long id){
        Account account = getAccounts().stream().filter(ac -> ac.getId().equals(id)).findFirst().orElse(null);
        if (account != null){
            account.setBalance(account.getBalance().subtract(amount));
            return account;
        }
        return null;
    }

}
