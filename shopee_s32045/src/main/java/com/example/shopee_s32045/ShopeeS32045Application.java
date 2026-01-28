package com.example.shopee_s32045;

import com.example.shopee_s32045.model.Cart;
import com.example.shopee_s32045.model.Customer;
import com.example.shopee_s32045.service.ShopService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ShopeeS32045Application {

    public static void main(String[] args) {
        SpringApplication.run(ShopeeS32045Application.class, args);
    }

    @Bean
    CommandLineRunner run(ShopService shopService) {
        return args -> {

            // === TEST DZIAŁANIA SKLEPU ===
            Customer customer = new Customer(1, 150);
            Cart cart = new Cart(customer);

            cart.addItemToCart("milk");
            cart.addItemToCart("milk");
            cart.addItemToCart("beer");

            boolean result = shopService.orderItems(cart);

            System.out.println("Zakup udany: " + result);
            System.out.println("Saldo po zakupach: " + customer.getBalance());
        };
    }
}