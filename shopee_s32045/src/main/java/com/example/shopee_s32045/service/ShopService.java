package com.example.shopee_s32045.service;

import com.example.shopee_s32045.model.Cart;
import com.example.shopee_s32045.model.Customer;
import com.example.shopee_s32045.model.Item;
import com.example.shopee_s32045.storage.Storage;
import org.springframework.stereotype.Service;

@Service
public class ShopService {

    private final Storage storage;

    public ShopService(Storage storage) {
        this.storage = storage;
    }

    public boolean orderItems(Cart cart) {

        int totalPrice = 0;

        for (String itemName : cart.getItemNames()) {
            Item item = storage.getItem(itemName);

            if (item != null) {
                totalPrice += item.getPrice();
            }
        }

        Customer customer = cart.getCustomer();

        if (customer.getBalance() >= totalPrice) {
            customer.subtractBalance(totalPrice);
            return true;
        }

        return false;
    }
}