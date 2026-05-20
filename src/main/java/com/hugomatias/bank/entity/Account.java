package com.hugomatias.bank.entity;

import java.math.BigDecimal;

public class Account {
    private String holderName;
    private Long id;
    private BigDecimal balance;

    public Account(String holderName, long id, BigDecimal balance) {
        this.holderName = holderName;
        this.id = id;
        this.balance = balance;
    }

    public Account() {
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getHolderName() {
        return holderName;
    }

    public void setHolderName(String holderName) {
        this.holderName = holderName;
    }
}
