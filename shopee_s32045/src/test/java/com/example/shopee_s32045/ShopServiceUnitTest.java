package com.example.shopee_s32045;

import com.example.shopee_s32045.model.Cart;
import com.example.shopee_s32045.model.Customer;
import com.example.shopee_s32045.model.Item;
import com.example.shopee_s32045.service.ShopService;
import com.example.shopee_s32045.storage.Storage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ShopServiceUnitTest {

    @Mock
    private Storage storage;          // zależność zamockowana
    private ShopService shopService;  // klasa testowana

    @BeforeEach
    void setUp() {
        shopService = new ShopService(storage);
    }

    @Test
    void order_success_with_mocked_storage() {
        when(storage.getItem("milk")).thenReturn(new Item("milk", 10));
        when(storage.getItem("beer")).thenReturn(new Item("beer", 15));
        when(storage.getItem("unknown")).thenReturn(null); // brak w sklepie → ignoruj

        Customer customer = new Customer(1, 150);
        Cart cart = new Cart(customer);
        cart.addItemToCart("milk");
        cart.addItemToCart("milk");
        cart.addItemToCart("beer");
        cart.addItemToCart("unknown");

        boolean result = shopService.orderItems(cart);

        Assertions.assertTrue(result);
        Assertions.assertEquals(115, customer.getBalance()); // 150 - (10+10+15)
    }

    @Test
    void order_fails_when_not_enough_money_with_mocked_storage() {
        when(storage.getItem("beer")).thenReturn(new Item("beer", 15));

        Customer customer = new Customer(1, 10);
        Cart cart = new Cart(customer);
        cart.addItemToCart("beer");

        boolean result = shopService.orderItems(cart);

        Assertions.assertFalse(result);
        Assertions.assertEquals(10, customer.getBalance()); // saldo bez zmian
    }

    @Test
    void unknown_items_are_ignored_with_mocked_storage() {
        when(storage.getItem("milk")).thenReturn(new Item("milk", 10));
        when(storage.getItem("unknown")).thenReturn(null);

        Customer customer = new Customer(1, 50);
        Cart cart = new Cart(customer);
        cart.addItemToCart("milk");
        cart.addItemToCart("unknown");

        boolean result = shopService.orderItems(cart);

        Assertions.assertTrue(result);
        Assertions.assertEquals(40, customer.getBalance()); // 50 - 10
    }
}
