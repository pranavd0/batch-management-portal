package com.batchmanagementportal;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * File Name: BatchManagementPortalApplication.java
 * Description: Entry point for the batch-management-portal Spring Boot application.
 *              Bootstraps auto-configuration, component scanning, and the embedded web server.
 * Author: Pranav Dhawale (pranavd0)
 * Input: Command-line arguments passed at startup.
 * Expected Output: Running Spring Boot application listening on the configured HTTP port (default 8080).
 * Algorithm: Delegates initialization to SpringApplication.run().
 * Time Complexity: O(1) application bootstrap delegation (excluding Spring bean graph resolution).
 * Space Complexity: O(1) local stack overhead.
 * Important Assumptions: MongoDB is reachable at the URI specified in application.properties.
 * Dependencies: Spring Boot Starter WebMVC, Spring Data MongoDB.
 */
@SpringBootApplication
public class BatchManagementPortalApplication {

    public static void main(String[] args) {
        SpringApplication.run(BatchManagementPortalApplication.class, args);
    }
}
