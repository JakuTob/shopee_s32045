package com.example.shopee_s32045;

import com.example.shopee_s32045.model.Cart;
import com.example.shopee_s32045.model.Customer;
import com.example.shopee_s32045.model.Item;
import com.example.shopee_s32045.service.ShopService;
import com.example.shopee_s32045.storage.Storage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.mockito.Mockito.when;
class ShopServiceUnitTest {

    @Test
    void order_success_with_mocked_storage() {
        // Arrange: mock magazynu
        Storage storage = Mockito.mock(Storage.class);
        when(storage.getItem("milk")).thenReturn(new Item("milk", 10));
        when(storage.getItem("beer")).thenReturn(new Item("beer", 15));
        when(storage.getItem("unknown")).thenReturn(null); // brak w sklepie → ignorujemy

        ShopService shopService = new ShopService(storage);

        Customer customer = new Customer(1, 150);
        Cart cart = new Cart(customer);
        cart.addItemToCart("milk");
        cart.addItemToCart("milk");
        cart.addItemToCart("beer");
        cart.addItemToCart("unknown"); // ignorowane

        boolean result = shopService.orderItems(cart);

        Assertions.assertTrue(result);
        Assertions.assertEquals(115, customer.getBalance()); // 150 - (10+10+15)
    }

    @Test
    void order_fails_when_not_enough_money_with_mocked_storage() {
        Storage storage = Mockito.mock(Storage.class);
        when(storage.getItem("beer")).thenReturn(new Item("beer", 15));

        ShopService shopService = new ShopService(storage);

        Customer customer = new Customer(1, 10);
        Cart cart = new Cart(customer);
        cart.addItemToCart("beer");

        boolean result = shopService.orderItems(cart);

        Assertions.assertFalse(result);
        Assertions.assertEquals(10, customer.getBalance()); // saldo bez zmian
    }

    @Test
    void unknown_items_are_ignored_with_mocked_storage() {
        Storage storage = Mockito.mock(Storage.class);
        when(storage.getItem("milk")).thenReturn(new Item("milk", 10));
        when(storage.getItem("unknown")).thenReturn(null);

        ShopService shopService = new ShopService(storage);

        Customer customer = new Customer(1, 50);
        Cart cart = new Cart(customer);
        cart.addItemToCart("milk");
        cart.addItemToCart("unknown"); // brak → ignoruj

        boolean result = shopService.orderItems(cart);

        Assertions.assertTrue(result);
        Assertions.assertEquals(40, customer.getBalance()); // 50 - 10
    }
}
