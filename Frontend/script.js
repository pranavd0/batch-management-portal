/**
 * File Name: script.js
 * Description: Client-side Fetch API integration for batch-management-portal CRUD and health check operations.
 * Author: Pranav Dhawale (pranavd0)
 * Input: DOM form fields (batchId, batchName, batchFees) and user button actions.
 * Expected Output: HTTP requests to Spring Boot REST endpoints and formatted server responses in #output.
 * Algorithm: Reads form inputs, performs basic client validation, dispatches async fetch() calls, and formats JSON output.
 * Time Complexity: O(n) client rendering when formatting n returned batch records.
 * Space Complexity: O(n) for storing serialized response payload text.
 * Important Assumptions: Spring Boot backend is running on localhost:8080 (or same origin if served by Spring Boot).
 * Dependencies: Modern browser Fetch API, Frontend/index.html DOM element IDs.
 */

// Use relative URLs when served directly by Spring Boot on port 8080; fall back to localhost:8080 for standalone Live Server / file:// usage.
const API_BASE = (window.location.protocol === "file:" || window.location.port !== "8080")
    ? "http://localhost:8080"
    : "";
const BATCHES_URL = `${API_BASE}/batches`;

/**
 * Creates a new batch record via POST /batches.
 */
async function addBatch() {
    const name = document.getElementById("batchName").value.trim();
    const feesValue = document.getElementById("batchFees").value;

    if (!name || feesValue === "" || Number(feesValue) < 0) {
        setOutput("Validation Error: Please enter a non-empty Batch Name and non-negative Batch Fees.");
        return;
    }

    const batch = { name, fees: Number(feesValue) };

    try {
        const response = await fetch(BATCHES_URL, {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(batch)
        });
        await showResponse(response);
    } catch (error) {
        showNetworkError(error);
    }
}

/**
 * Fetches all batch records via GET /batches.
 */
async function getBatches() {
    try {
        const response = await fetch(BATCHES_URL);
        await showResponse(response);
    } catch (error) {
        showNetworkError(error);
    }
}

/**
 * Fetches a single batch record by ID via GET /batches/id/{id}.
 */
async function getBatch() {
    const id = document.getElementById("batchId").value.trim();
    if (!id) {
        setOutput("Validation Error: Please enter a Batch ID to search.");
        return;
    }

    try {
        const response = await fetch(`${BATCHES_URL}/id/${encodeURIComponent(id)}`);
        await showResponse(response);
    } catch (error) {
        showNetworkError(error);
    }
}

/**
 * Updates an existing batch record via PUT /batches/id/{id}.
 */
async function updateBatch() {
    const id = document.getElementById("batchId").value.trim();
    const name = document.getElementById("batchName").value.trim();
    const feesValue = document.getElementById("batchFees").value;

    if (!id || !name || feesValue === "" || Number(feesValue) < 0) {
        setOutput("Validation Error: Please enter Batch ID, Batch Name, and non-negative Batch Fees.");
        return;
    }

    const batch = { name, fees: Number(feesValue) };

    try {
        const response = await fetch(`${BATCHES_URL}/id/${encodeURIComponent(id)}`, {
            method: "PUT",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(batch)
        });
        await showResponse(response);
    } catch (error) {
        showNetworkError(error);
    }
}

/**
 * Deletes a batch record by ID via DELETE /batches/id/{id}.
 */
async function deleteBatch() {
    const id = document.getElementById("batchId").value.trim();
    if (!id) {
        setOutput("Validation Error: Please enter a Batch ID to delete.");
        return;
    }

    try {
        const response = await fetch(`${BATCHES_URL}/id/${encodeURIComponent(id)}`, {
            method: "DELETE"
        });
        await showResponse(response);
    } catch (error) {
        showNetworkError(error);
    }
}

/**
 * Checks backend server availability via GET /check.
 */
async function checkHealth() {
    try {
        const response = await fetch(`${API_BASE}/check`);
        await showResponse(response);
    } catch (error) {
        showNetworkError(error);
    }
}

/**
 * Clears input fields and resets the response panel.
 */
function clearForm() {
    document.getElementById("batchId").value = "";
    document.getElementById("batchName").value = "";
    document.getElementById("batchFees").value = "";
    setOutput("Ready. Select an action above to interact with the backend API.");
}

/**
 * Formats and displays the HTTP status code and response body.
 *
 * @param {Response} response Fetch API Response object
 */
async function showResponse(response) {
    const rawText = await response.text();
    let formattedBody = rawText;

    if (rawText) {
        try {
            formattedBody = JSON.stringify(JSON.parse(rawText), null, 2);
        } catch {
            formattedBody = rawText;
        }
    } else if (response.status === 204) {
        formattedBody = "(No Content - operation completed successfully)";
    }

    setOutput(`Status Code : ${response.status} ${response.statusText}\n\n${formattedBody}`);
}

function showNetworkError(error) {
    setOutput(`Network Error: Unable to reach backend at ${API_BASE || window.location.origin}.\nDetails: ${error.message}`);
}

function setOutput(text) {
    document.getElementById("output").textContent = text;
}
