package com.batchmanagementportal.controller;

import com.batchmanagementportal.model.BatchEntry;
import com.batchmanagementportal.service.BatchEntryService;
import org.bson.types.ObjectId;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * File Name: BatchEntryController.java
 * Description: REST API controller handling CRUD HTTP requests for batches in batch-management-portal.
 * Author: Pranav Dhawale (pranavd0)
 * Input: HTTP requests (GET, POST, PUT, DELETE) with JSON BatchEntry payloads or ObjectId path variables.
 * Expected Output: ResponseEntity containing JSON batch data or appropriate HTTP status codes (200, 201, 204, 400, 404).
 * Algorithm: Validates inputs, delegates CRUD operations to BatchEntryService, and maps results to HTTP responses.
 * Time Complexity: O(1) for single-record endpoints; O(n) for retrieving all n batch entries.
 * Space Complexity: O(1) for single-record endpoints; O(n) for listing all records.
 * Important Assumptions: Batch names must be non-blank, fees must be non-negative, and IDs are valid 24-hex ObjectIds.
 * Dependencies: Spring WebMVC, BatchEntryService, BatchEntry model, BSON ObjectId.
 */
@RestController
@RequestMapping("/batches")
@CrossOrigin(origins = "*")
public class BatchEntryController {

    private final BatchEntryService batchEntryService;

    public BatchEntryController(BatchEntryService batchEntryService) {
        this.batchEntryService = batchEntryService;
    }

    /**
     * Retrieves all stored batch entries.
     * Endpoint: GET /batches
     */
    @GetMapping
    public ResponseEntity<List<BatchEntry>> getAll() {
        List<BatchEntry> allData = batchEntryService.getAll();
        if (allData == null || allData.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(allData, HttpStatus.OK);
    }

    /**
     * Retrieves a single batch entry by its MongoDB ObjectId.
     * Endpoint: GET /batches/id/{id}
     */
    @GetMapping("/id/{id}")
    public ResponseEntity<BatchEntry> getBatchEntryById(@PathVariable ObjectId id) {
        Optional<BatchEntry> batchEntry = batchEntryService.findById(id);
        return batchEntry
                .map(entry -> new ResponseEntity<>(entry, HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    /**
     * Creates a new batch entry.
     * Endpoint: POST /batches
     */
    @PostMapping
    public ResponseEntity<BatchEntry> createEntry(@RequestBody BatchEntry batchEntry) {
        if (!isValidBatch(batchEntry)) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

        try {
            batchEntry.setName(batchEntry.getName().trim());
            BatchEntry savedEntry = batchEntryService.saveEntry(batchEntry);
            return new ResponseEntity<>(savedEntry, HttpStatus.CREATED);
        } catch (Exception exception) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    /**
     * Updates an existing batch entry by its MongoDB ObjectId.
     * Endpoint: PUT /batches/id/{id}
     */
    @PutMapping("/id/{id}")
    public ResponseEntity<BatchEntry> updateEntryById(@PathVariable ObjectId id, @RequestBody BatchEntry batchEntry) {
        if (!isValidBatch(batchEntry)) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

        BatchEntry existing = batchEntryService.findById(id).orElse(null);
        if (existing == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        existing.setName(batchEntry.getName().trim());
        existing.setFees(batchEntry.getFees());
        BatchEntry updated = batchEntryService.saveEntry(existing);
        return new ResponseEntity<>(updated, HttpStatus.OK);
    }

    /**
     * Deletes a batch entry by its MongoDB ObjectId.
     * Endpoint: DELETE /batches/id/{id}
     */
    @DeleteMapping("/id/{id}")
    public ResponseEntity<Void> deleteEntryById(@PathVariable ObjectId id) {
        if (!batchEntryService.existsById(id)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        batchEntryService.deleteById(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    /**
     * Handles invalid ObjectId path parameters gracefully instead of exposing a generic 500 error.
     */
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<Map<String, String>> handleInvalidObjectId(MethodArgumentTypeMismatchException exception) {
        return new ResponseEntity<>(
                Map.of("error", "Invalid batch ID format. Expected a 24-character hexadecimal ObjectId."),
                HttpStatus.BAD_REQUEST
        );
    }

    private boolean isValidBatch(BatchEntry batchEntry) {
        return batchEntry != null
                && batchEntry.getName() != null
                && !batchEntry.getName().trim().isEmpty()
                && batchEntry.getFees() >= 0;
    }
}
