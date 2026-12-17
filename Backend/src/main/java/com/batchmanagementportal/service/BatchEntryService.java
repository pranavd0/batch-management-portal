package com.batchmanagementportal.service;

import com.batchmanagementportal.model.BatchEntry;
import com.batchmanagementportal.repository.BatchEntryRepository;
import org.bson.types.ObjectId;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * File Name: BatchEntryService.java
 * Description: Service layer encapsulating business logic and repository delegation for batch management.
 * Author: Pranav Dhawale (pranavd0)
 * Input: BatchEntry domain objects and ObjectId identifiers from the controller layer.
 * Expected Output: Created, retrieved, updated, or deleted BatchEntry records.
 * Algorithm: Delegates persistence operations to the injected BatchEntryRepository bean.
 * Time Complexity: O(1) per single-record lookup/save/delete; O(n) when fetching all n records.
 * Space Complexity: O(1) for single-record operations; O(n) for getAll() results.
 * Important Assumptions: Validation of user input is handled before persistence.
 * Dependencies: Spring Framework @Service, BatchEntryRepository, BatchEntry, BSON ObjectId.
 */
@Service
public class BatchEntryService {

    private final BatchEntryRepository batchEntryRepository;

    // Constructor injection promotes immutability and makes the service straightforward to unit test.
    public BatchEntryService(BatchEntryRepository batchEntryRepository) {
        this.batchEntryRepository = batchEntryRepository;
    }

    /**
     * Persists a new batch entry or updates an existing one.
     *
     * @param batchEntry the batch entity to save
     * @return the saved batch entity including its generated id
     */
    public BatchEntry saveEntry(BatchEntry batchEntry) {
        return batchEntryRepository.save(batchEntry);
    }

    /**
     * Retrieves all batch records from MongoDB.
     *
     * @return list of all batch entries
     */
    public List<BatchEntry> getAll() {
        return batchEntryRepository.findAll();
    }

    /**
     * Finds a batch entry by its MongoDB ObjectId.
     *
     * @param id unique batch identifier
     * @return optional containing the matching batch entry if found
     */
    public Optional<BatchEntry> findById(ObjectId id) {
        return batchEntryRepository.findById(id);
    }

    /**
     * Checks whether a batch entry exists for the given ObjectId.
     *
     * @param id unique batch identifier
     * @return true if a record exists, false otherwise
     */
    public boolean existsById(ObjectId id) {
        return batchEntryRepository.existsById(id);
    }

    /**
     * Deletes a batch entry by its MongoDB ObjectId.
     *
     * @param id unique batch identifier
     */
    public void deleteById(ObjectId id) {
        batchEntryRepository.deleteById(id);
    }
}
