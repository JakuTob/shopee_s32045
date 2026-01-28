package com.example.shopee_s32045.storage;

import com.example.shopee_s32045.model.Item;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class Storage {

    private Map<String, Item> items = new HashMap<>();

    public Storage() {
        items.put("milk", new Item("milk", 10));
        items.put("beer", new Item("beer", 15));
        items.put("bread", new Item("bread", 5));
    }

    public Item getItem(String name) {
        return items.get(name);
    }
}