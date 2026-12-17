package com.batchmanagementportal.repository;

import com.batchmanagementportal.model.BatchEntry;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

/**
 * File Name: BatchEntryRepository.java
 * Description: Data access repository interface for performing CRUD operations on BatchEntry documents.
 * Author: Pranav Dhawale (pranavd0)
 * Input: BatchEntry entities and ObjectId keys.
 * Expected Output: Persisted, retrieved, or deleted MongoDB documents in the BatchDetails collection.
 * Algorithm: Inherits standard Spring Data MongoRepository proxy implementations.
 * Time Complexity: O(1) for key-based operations with primary _id index; O(n) for full collection scans.
 * Space Complexity: O(n) for returning n documents in collection queries.
 * Important Assumptions: MongoDB connection is active and the BatchDetails collection is accessible.
 * Dependencies: Spring Data MongoDB, BatchEntry model, BSON ObjectId.
 */
public interface BatchEntryRepository extends MongoRepository<BatchEntry, ObjectId> {
}
