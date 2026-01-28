package com.example.shopee_s32045.model;

import java.util.ArrayList;
import java.util.List;

public class Cart {

    private Customer customer;
    private List<String> itemNames = new ArrayList<>();

    public Cart(Customer customer) {
        this.customer = customer;
    }

    public void addItemToCart(String name) {
        itemNames.add(name);
    }

    public List<String> getItemNames() {
        return itemNames;
    }

    public Customer getCustomer() {
        return customer;
    }
}