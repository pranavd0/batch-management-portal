package com.batchmanagementportal.controller;

import com.batchmanagementportal.model.BatchEntry;
import com.batchmanagementportal.service.BatchEntryService;
import org.bson.types.ObjectId;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * File Name: BatchEntryControllerTest.java
 * Description: WebMVC unit tests covering HealthCheck and CRUD endpoints in BatchEntryController.
 * Author: Pranav Dhawale (pranavd0)
 * Input: Simulated HTTP requests via MockMvc and mocked BatchEntryService responses.
 * Expected Output: Verified HTTP status codes and JSON/text payloads across all endpoints.
 * Algorithm: Isolates the web layer with @WebMvcTest and stubs persistence with @MockitoBean.
 * Time Complexity: O(1) per test case.
 * Space Complexity: O(1).
 * Important Assumptions: Controller validation and exception handling operate independently of a live database.
 * Dependencies: JUnit 5, Spring Boot WebMVC Test, MockMvc, Mockito.
 */
@WebMvcTest({BatchEntryController.class, HealthCheck.class})
class BatchEntryControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private BatchEntryService batchEntryService;

    @Test
    void healthCheckReturnsLiveMessage() throws Exception {
        mockMvc.perform(get("/check"))
                .andExpect(status().isOk())
                .andExpect(content().string("batch-management-portal is Live"));
    }

    @Test
    void getAllReturnsBatchesWhenPresent() throws Exception {
        ObjectId id = new ObjectId("65f1a2b3c4d5e6f708192a3b");
        BatchEntry entry = buildBatch(id, "PPA", 25000);
        when(batchEntryService.getAll()).thenReturn(List.of(entry));

        mockMvc.perform(get("/batches"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(id.toHexString()))
                .andExpect(jsonPath("$[0].name").value("PPA"))
                .andExpect(jsonPath("$[0].fees").value(25000));
    }

    @Test
    void getAllReturnsNotFoundWhenEmpty() throws Exception {
        when(batchEntryService.getAll()).thenReturn(Collections.emptyList());

        mockMvc.perform(get("/batches"))
                .andExpect(status().isNotFound());
    }

    @Test
    void getByIdReturnsBatchWhenFound() throws Exception {
        ObjectId id = new ObjectId("65f1a2b3c4d5e6f708192a3b");
        BatchEntry entry = buildBatch(id, "Python Automation", 22000);
        when(batchEntryService.findById(id)).thenReturn(Optional.of(entry));

        mockMvc.perform(get("/batches/id/{id}", id.toHexString()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(id.toHexString()))
                .andExpect(jsonPath("$.name").value("Python Automation"))
                .andExpect(jsonPath("$.fees").value(22000));
    }

    @Test
    void getByIdReturnsBadRequestForMalformedObjectId() throws Exception {
        mockMvc.perform(get("/batches/id/not-a-valid-object-id"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").exists());
    }

    @Test
    void createEntryReturnsCreatedForValidPayload() throws Exception {
        ObjectId id = new ObjectId("65f1a2b3c4d5e6f708192a3b");
        BatchEntry saved = buildBatch(id, "Logic Building", 18000);
        when(batchEntryService.saveEntry(any(BatchEntry.class))).thenReturn(saved);

        mockMvc.perform(post("/batches")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"Logic Building\",\"fees\":18000}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(id.toHexString()))
                .andExpect(jsonPath("$.name").value("Logic Building"))
                .andExpect(jsonPath("$.fees").value(18000));
    }

    @Test
    void createEntryReturnsBadRequestForBlankName() throws Exception {
        mockMvc.perform(post("/batches")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"   \",\"fees\":18000}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void updateEntryReturnsOkWhenFound() throws Exception {
        ObjectId id = new ObjectId("65f1a2b3c4d5e6f708192a3b");
        BatchEntry existing = buildBatch(id, "PPA", 20000);
        BatchEntry updated = buildBatch(id, "PPA Updated", 25000);
        when(batchEntryService.findById(id)).thenReturn(Optional.of(existing));
        when(batchEntryService.saveEntry(any(BatchEntry.class))).thenReturn(updated);

        mockMvc.perform(put("/batches/id/{id}", id.toHexString())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"PPA Updated\",\"fees\":25000}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("PPA Updated"))
                .andExpect(jsonPath("$.fees").value(25000));
    }

    @Test
    void deleteEntryReturnsNoContentWhenExists() throws Exception {
        ObjectId id = new ObjectId("65f1a2b3c4d5e6f708192a3b");
        when(batchEntryService.existsById(id)).thenReturn(true);

        mockMvc.perform(delete("/batches/id/{id}", id.toHexString()))
                .andExpect(status().isNoContent());

        verify(batchEntryService).deleteById(id);
    }

    @Test
    void deleteEntryReturnsNotFoundWhenMissing() throws Exception {
        ObjectId id = new ObjectId("65f1a2b3c4d5e6f708192a3b");
        when(batchEntryService.existsById(id)).thenReturn(false);

        mockMvc.perform(delete("/batches/id/{id}", id.toHexString()))
                .andExpect(status().isNotFound());
    }

    private BatchEntry buildBatch(ObjectId id, String name, int fees) {
        BatchEntry entry = new BatchEntry();
        entry.setId(id);
        entry.setName(name);
        entry.setFees(fees);
        return entry;
    }
}
