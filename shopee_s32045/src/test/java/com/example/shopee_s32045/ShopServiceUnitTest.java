package com.example.shopee_s32045;

import com.example.shopee_s32045.model.Cart;
import com.example.shopee_s32045.model.Customer;
import com.example.shopee_s32045.service.ShopService;
import com.example.shopee_s32045.storage.Storage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class ShopServiceUnitTest {

    @Test
    void order_success() {
        Storage storage = new Storage();
        ShopService shopService = new ShopService(storage);

        Customer customer = new Customer(1, 150);
        Cart cart = new Cart(customer);

        cart.addItemToCart("milk");
        cart.addItemToCart("milk");
        cart.addItemToCart("beer");

        boolean result = shopService.orderItems(cart);

        Assertions.assertTrue(result);
        Assertions.assertEquals(115, customer.getBalance());
    }

    @Test
    void order_fails_when_not_enough_money() {
        Storage storage = new Storage();
        ShopService shopService = new ShopService(storage);

        Customer customer = new Customer(1, 10);
        Cart cart = new Cart(customer);

        cart.addItemToCart("beer"); // 15

        boolean result = shopService.orderItems(cart);

        Assertions.assertFalse(result);
        Assertions.assertEquals(10, customer.getBalance());
    }

    @Test
    void unknown_item_is_ignored() {
        Storage storage = new Storage();
        ShopService shopService = new ShopService(storage);

        Customer customer = new Customer(1, 100);
        Cart cart = new Cart(customer);

        cart.addItemToCart("milk");      // +10
        cart.addItemToCart("unknown");   // ignorujemy
        cart.addItemToCart("beer");      // +15

        boolean result = shopService.orderItems(cart);

        Assertions.assertTrue(result);
        Assertions.assertEquals(75, customer.getBalance());
    }
}