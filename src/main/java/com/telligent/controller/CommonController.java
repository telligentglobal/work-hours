package com.telligent.controller;


import com.fasterxml.jackson.databind.ObjectMapper;
import com.telligent.config.EntityRegistry;
import com.telligent.model.Person;
import com.telligent.model.Personal;
import com.telligent.repository.CommonRepository;
import com.telligent.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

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

    // @Autowired
    //private ValidationUtil validationUtil;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping(consumes = {"multipart/form-data", "application/json", "application/octet-stream"})    public ResponseEntity<?> saveOrUpdateEntity(
            @RequestParam String entity,
            @RequestPart("payload") Map<String, Object> payload,
            @RequestPart(value = "file", required = false) MultipartFile file
    ) throws  IOException {
        return handleSaveOrUpdate(entity, payload, file, false);
    }

    @GetMapping
    public ResponseEntity<?> getData(
            @RequestParam String entity,
            @RequestParam Map<String, String> allParams,
            @RequestParam(required = false, defaultValue = "updatedDate") String sortField,
            @RequestParam(required = false, defaultValue = "desc") String sortDir
    ) {
        if (!entityRegistry.isEntitySupported(entity)) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Entity '" + entity + "' is not supported.");
        }

        Class<?> entityClass = entityRegistry.getEntityClass(entity);

        Set<String> reserved = Set.of("entity", "page", "sizę", "sortField", "sortDir");

        Map<String, Object> filters = allParams.entrySet().stream()
                .filter(e -> !reserved.contains(e.getKey()))
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));

        List<?> result = commonRepository.searchWithFilters(
                entityClass,
                filters,
                sortField,
                sortDir.equalsIgnoreCase("desc")
        );

        return ResponseEntity.ok(result);
    }


    private ResponseEntity<?> handleSaveOrUpdate(String entity, Map<String, Object> payload,MultipartFile file, boolean isUpdate) throws IOException {
        if (!entityRegistry.isEntitySupported(entity)) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Entity '" + entity + "' is not supported.");
        }

        Class<?> entityClass = entityRegistry.getEntityClass(entity);
        try {
            Object obj = objectMapper.convertValue(payload, entityClass);
            if (entity.equalsIgnoreCase("personal")){
                Personal personal = (Personal)obj;
                personal.setPicture(file.getBytes());
                obj = personal;
            }

            if (entity.equalsIgnoreCase("person")){
                Person personal = (Person)obj;
                personal.setPicture(file.getBytes());
                obj = personal;
            }
            return ResponseEntity.ok(commonRepository.save(obj));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Invalid request payload: " + e.getMessage());
        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error processing request: " + e.getMessage());
        }
    }
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> login) {
        String username = login.get("username");
        String rawPassword = login.get("password");

        Map<String, Object> filters = new HashMap<>();
        filters.put("username", username);

        List<?> users = commonRepository.searchWithFilters(entityRegistry.getEntityClass("User"), filters, null, false);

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
            System.out.println("Generated token in login Common controller: " + token);
            Map<String, Object> response = new HashMap<>();
            response.put("username", username);
            response.put("token", token);

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Authentication failed: " + e.getMessage());
        }
    }
}
