package com.telligent.controller;


import com.fasterxml.jackson.databind.ObjectMapper;
import com.telligent.repository.CommonRepository;
import com.telligent.config.EntityRegistry;


import com.telligent.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/data")
public class CommonController {

    @Autowired
    private CommonRepository commonRepository;

    @Autowired
    private EntityRegistry entityRegistry;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping
    public ResponseEntity<?> createOrUpdateEntity(
            @RequestParam String entity,
            @RequestBody Map<String, Object> payload
    ) {
        return handleSaveOrUpdate(entity, payload, false);
    }


    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> login) {
        String username = login.get("username");
        String rawPassword = login.get("password");

        Map<String, Object> filters = new HashMap<>();
        filters.put("username", username);

        List<?> users = commonRepository.search(entityRegistry.getEntityClass("User"), filters, 0, 1);

        if (users.isEmpty()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("User not found.");
        }

        Object user = users.get(0);
        try {
            Method getPassword = user.getClass().getMethod("getPassword");
            String storedPassword = (String) getPassword.invoke(user);

            if (!passwordEncoder.matches(rawPassword, storedPassword)) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid password.");
            }

            String token = jwtUtil.generateToken(username);
            Map<String, Object> response = new HashMap<>();
            response.put("username", username);
            response.put("token", token);

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Authentication failed: " + e.getMessage());
        }
    }

    private ResponseEntity<?> handleSaveOrUpdate(String entity, Map<String, Object> payload, boolean isUpdate) {
        if (!entityRegistry.isEntitySupported(entity)) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Entity '" + entity + "' is not supported.");
        }

        Class<?> entityClass = entityRegistry.getEntityClass(entity);
        try {
            Object obj = objectMapper.convertValue(payload, entityClass);

            Object saved;
            if (isUpdate) {
                saved = commonRepository.update(obj);
            } else {
                commonRepository.save(obj);
                saved = obj;
            }

            return ResponseEntity.ok(saved);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Invalid request payload: " + e.getMessage());
        }
    }
}
