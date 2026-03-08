package com.example.testcase.model;

import java.util.List;

/**
 * Payload format for importing story details and test cases from a JSON blob
 * (e.g. directly from a Gemini response).
 *
 * Expected JSON example:
 *
 * {
 *   "storyKey": "PROJ-123",
 *   "title": "User login feature",
 *   "description": "As a user I want to log in so that ...",
 *   "acceptanceCriteria": [
 *     "User can log in with valid email and password",
 *     "Error shown for invalid credentials"
 *   ],
 *   "testCases": [
 *     {
 *       "id": "TC-01",
 *       "title": "Valid login",
 *       "priority": "High",
 *       "severity": "High",
 *       "testType": "Functional",
 *       "steps": "1. Open app; 2. Enter valid credentials; 3. Click Login",
 *       "expected": "User is logged in successfully",
 *       "data": "email=test@example.com; password=Valid@123"
 *     }
 *   ]
 * }
 */
public class StoryPayload {

    private String storyKey;
    private String title;
    private String description;
    private List<String> acceptanceCriteria;
    private List<TestCase> testCases;

    public String getStoryKey() {
        return storyKey;
    }

    public void setStoryKey(String storyKey) {
        this.storyKey = storyKey;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<String> getAcceptanceCriteria() {
        return acceptanceCriteria;
    }

    public void setAcceptanceCriteria(List<String> acceptanceCriteria) {
        this.acceptanceCriteria = acceptanceCriteria;
    }

    public List<TestCase> getTestCases() {
        return testCases;
    }

    public void setTestCases(List<TestCase> testCases) {
        this.testCases = testCases;
    }
}


