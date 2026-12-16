package com.example.demojsonlogging.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/log-test")
public class LogTestController {

    private static final Logger log =
            LoggerFactory.getLogger(LogTestController.class);

    @GetMapping("/exception")
    public ResponseEntity<String> testException() {

        try {
            throw new RuntimeException("Test JSON Exception Logging");

        } catch (Exception e) {

            log.error("An error occurred while testing JSON logging", e);

            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Exception logged successfully");
        }
    }
}
