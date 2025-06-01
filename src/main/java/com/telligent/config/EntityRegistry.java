package com.telligent.config;

import com.telligent.model.*;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class EntityRegistry {

    private final Map<String, Class<?>> entityMap = new HashMap<>();

    @PostConstruct
    public void init() {
        entityMap.put("User", User.class);

        entityMap.put("person", Person.class);
        entityMap.put("Personal", Personal.class);
        entityMap.put("personal_his",PersonalHistory.class);

        entityMap.put("contact", Contact.class);
        entityMap.put("contact_history", ContactHistory.class);

        entityMap.put("organization", Organization.class);
        entityMap.put("organization_history", OrganizationHistory.class);



        // Add more entities here as needed
    }

    public Class<?> getEntityClass(String name) {
        return entityMap.get(name);
    }

    public boolean isEntitySupported(String name) {
        return entityMap.containsKey(name);
    }
}

