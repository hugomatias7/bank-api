package com.hugomatias.bank.controller;

import com.hugomatias.bank.dto.DepositRequest;
import com.hugomatias.bank.entity.Account;
import com.hugomatias.bank.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;
import java.math.BigDecimal;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    @Autowired
    private AccountService accountService;


    @GetMapping
    public List<Account> getAccount(){
        return accountService.getAccounts();
    }

    @GetMapping("/{id}")
    public Account getAccountById(@PathVariable Long id){
        return accountService.getById(id);
    }

    @PostMapping("/{id}/deposit")
    public Account deposit(@PathVariable Long id,@RequestBody DepositRequest amount){
        BigDecimal depositAmount = new BigDecimal(amount.getAmount());
        return accountService.deposit(depositAmount,id);
    }

    @PostMapping("/{id}/withdrawal")
    public Account withdrawal(@PathVariable Long id,@RequestBody DepositRequest amount){
        BigDecimal withdrawalAmount = new BigDecimal(amount.getAmount());
        return accountService.withdrawal(withdrawalAmount,id);
    }

    @PostMapping
    public Account createAccount(@RequestBody Account account){
        accountService.addAccount(account);
        return account;
    }
}