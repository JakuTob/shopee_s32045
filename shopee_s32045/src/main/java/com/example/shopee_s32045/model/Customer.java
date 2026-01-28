package com.example.shopee_s32045.model;

public class Customer {
    private int id;
    private int balance;

    public Customer(int id, int balance) {
        this.id = id;
        this.balance = balance;
    }

    public int getId() { 
        return id;
    }

    public int getBalance() { return balance; }

    public void subtractBalance(int value) {
        this.balance -= value;
    }
}