package com.telligent.controller;

import com.telligent.model.User;
import com.telligent.repository.CommonRepository;
import com.telligent.config.EntityRegistry;
import com.telligent.util.JwtUtil;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/api")
public class LoginController {

    @Autowired
    private CommonRepository commonRepository;

    @Autowired
    private EntityRegistry entityRegistry;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private PasswordEncoder passwordEncoder;

    private static final Logger logger = LoggerFactory.getLogger(LoginController.class);


    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> login) {
        logger.info("Login request received: ");
        String username = login.get("username");
        String rawPassword = login.get("password");

        Map<String, String> filters = new HashMap<>();
        filters.put("username", username);

        List<?> users = commonRepository.searchWithFilters(entityRegistry.getEntityClass("user"), null,filters, null, false);

        if (users.isEmpty()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("User not found.");
        }

        User user = (User)users.get(0);
        try {
            Method getPassword = user.getClass().getMethod("getPassword");
            String storedPassword = (String) getPassword.invoke(user);

            if (!passwordEncoder.matches(rawPassword, storedPassword)) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid password.");
            }

            String token = jwtUtil.generateToken(username);
            System.out.println("Generated token in login : " + token);
            Map<String, Object> response = new HashMap<>();
            response.put("username", username);
            response.put("token", token);
            response.put("userId", user.getUser_id());

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Authentication failed: " + e.getMessage());
        }
    }

    @GetMapping("/test")
    public ResponseEntity<String> hello() {
        return new ResponseEntity<>("Test Controller New!", HttpStatus.OK);
    }

    @PostMapping("/validateToken")
    public ResponseEntity<?> validateToken(@RequestBody Map<String, String> user){
        String token = user.get("token");
        String username = user.get("username");
        System.out.println("token  in validateToken : " + token);
        if (token == null || token.trim().isEmpty()) {
            return ResponseEntity.badRequest().body("Token cannot be null or empty.");
        }

        if (username == null || username.trim().isEmpty()) {
            return ResponseEntity.badRequest().body("Username cannot be null or empty.");
        }

        if(jwtUtil.validateToken(user.get("token"),user.get("username"))){
            return new ResponseEntity<>(HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
    }

    @PostMapping("/logout")
    public ResponseEntity<?> logout(@RequestBody Map<String, String> user){
        if(jwtUtil.validateToken(user.get("token"),user.get("username"))){
            return new ResponseEntity<>(HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
    }
}
