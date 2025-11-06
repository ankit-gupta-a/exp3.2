package com.example.entity;

import javax.persistence.*;

@Entity
@Table(name="Account")
public class Account {
    @Id
    private int accountId;
    private double balance;

    public Account() {}
    public Account(int accountId, double balance) {
        this.accountId = accountId;
        this.balance = balance;
    }
    // getters and setters
}