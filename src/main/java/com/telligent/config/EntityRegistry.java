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
        entityMap.put("user", User.class);

        entityMap.put("person", Person.class);
        entityMap.put("person_history", PersonHistory.class);

        entityMap.put("contact", Contact.class);
        entityMap.put("contact_history", ContactHistory.class);

        entityMap.put("organization", Organization.class);
        entityMap.put("organization_history", OrganizationHistory.class);

        entityMap.put("compensation", Compensation.class);
        entityMap.put("compensation_history", CompensationHistory.class);




    }

    public Class<?> getEntityClass(String name) {
        return entityMap.get(name);
    }

    public boolean isEntitySupported(String name) {
        return entityMap.containsKey(name);
    }
}

