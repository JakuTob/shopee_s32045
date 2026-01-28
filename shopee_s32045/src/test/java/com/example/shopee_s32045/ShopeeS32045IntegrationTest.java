package com.example.shopee_s32045;

import com.example.shopee_s32045.model.Cart;
import com.example.shopee_s32045.model.Customer;
import com.example.shopee_s32045.service.ShopService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class ShopeeS32045IntegrationTest {

    @Autowired
    private ShopService shopService;

    @Test
    void integrationOrderTest() {
        Customer customer = new Customer(1, 150);
        Cart cart = new Cart(customer);

        cart.addItemToCart("milk");
        cart.addItemToCart("milk");
        cart.addItemToCart("beer");

        boolean result = shopService.orderItems(cart);

        Assertions.assertTrue(result);
        Assertions.assertEquals(115, customer.getBalance());
    }
}