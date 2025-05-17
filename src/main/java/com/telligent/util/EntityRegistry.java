package com.telligent.util;

import com.telligent.model.Product;
import com.telligent.model.Test;
import com.telligent.model.User;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class EntityRegistry {

    private final Map<String, Class<?>> entityMap = new HashMap<>();

    @PostConstruct
    public void init() {
        entityMap.put("Test", Test.class);
        entityMap.put("Product", Product.class);
        entityMap.put("User", User.class);
        // Add more entities here as needed
    }

    public Class<?> getEntityClass(String name) {
        return entityMap.get(name);
    }

    public boolean isEntitySupported(String name) {
        return entityMap.containsKey(name);
    }
}

