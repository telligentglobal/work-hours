package com.telligent.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class TestController {

    @Operation(summary = "Test endpoint", description = "Returns a test message from the TestController.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully retrieved the test message"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @GetMapping("/test")
    public ResponseEntity<String> hello() {
        return new ResponseEntity<>("Test Controller New!", HttpStatus.OK);
    }
}