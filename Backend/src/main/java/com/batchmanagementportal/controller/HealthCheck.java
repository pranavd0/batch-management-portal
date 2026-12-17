package com.batchmanagementportal.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * File Name: HealthCheck.java
 * Description: REST controller exposing a lightweight health-check endpoint for batch-management-portal.
 * Author: Pranav Dhawale (pranavd0)
 * Input: HTTP GET request to /check (or /Check).
 * Expected Output: Plain text confirmation string indicating the service is running.
 * Algorithm: Direct constant string response returned by the controller handler.
 * Time Complexity: O(1).
 * Space Complexity: O(1).
 * Important Assumptions: Spring WebMVC dispatcher servlet is running.
 * Dependencies: Spring WebMVC annotations.
 */
@RestController
@CrossOrigin(origins = "*")
public class HealthCheck {

    @GetMapping({"/check", "/Check"})
    public String check() {
        return "batch-management-portal is Live";
    }
}
