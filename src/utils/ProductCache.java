package utils;

import entity.Product;

import java.util.LinkedHashMap;
import java.util.Map;

public class ProductCache {
    private LinkedHashMap<String, Product> cache;

    public ProductCache(int capacity) {
        this.cache = new LinkedHashMap<>(capacity, 0.75f, true) {
            @Override
            protected boolean removeEldestEntry(Map.Entry<String, Product> eldest) {
                return size() > capacity;
            }
        };
    }

    public void put(String key, Product products) {
        cache.put(key, products);
    }

    public Product get(String key) {
        return cache.get(key);
    }

    public boolean contains(String key) {
        return cache.containsKey(key);
    }
}
