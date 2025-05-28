package com.telligent.config;

import com.telligent.model.EmpOrganization;
import com.telligent.model.Person;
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
        entityMap.put("User", User.class);
        entityMap.put("EmpOrganization", EmpOrganization.class);
        entityMap.put("person", Person.class);
        entityMap.put("Personal", com.telligent.model.Personal.class);
        entityMap.put("contact", com.telligent.model.Contact.class);

        //entityMap.put("PersonalDetail", com.telligent.model.PersonalDetail.class);

        // Add more entities here as needed
    }

    public Class<?> getEntityClass(String name) {
        return entityMap.get(name);
    }

    public boolean isEntitySupported(String name) {
        return entityMap.containsKey(name);
    }
}

