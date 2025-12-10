package com.insuranceform.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Singleton class that manages persistence of Case and FormTemplate objects.
 * Handles loading from and saving to JSON storage, and provides query helpers.
 */
public class DataStore {
    private static DataStore instance;
    private List<Case> cases;
    private List<FormTemplate> formTemplates;

    private DataStore() {
        this.cases = new ArrayList<>();
        this.formTemplates = new ArrayList<>();
    }

    /**
     * Returns the singleton instance of DataStore.
     */
    public static DataStore getInstance() {
        if (instance == null) {
            instance = new DataStore();
        }
        return instance;
    }

    /**
     * Loads data from disk (JSON files).
     * TODO: Implement JSON deserialization
     */
    public void loadFromDisk() {
        // Implementation will load from JSON files
        System.out.println("Loading data from disk...");
    }

    /**
     * Saves a specific case to disk.
     * TODO: Implement JSON serialization
     */
    public void saveCase(Case c) {
        if (c != null) {
            // Implementation will serialize Case to JSON
            System.out.println("Saving case: " + c.getCode());
        }
    }

    /**
     * Saves a specific form template to disk.
     * TODO: Implement JSON serialization
     */
    public void saveFormTemplate(FormTemplate ft) {
        if (ft != null) {
            // Implementation will serialize FormTemplate to JSON
            System.out.println("Saving form template: " + ft.getName());
        }
    }

    /**
     * Retrieves all cases.
     */
    public List<Case> getCases() {
        return new ArrayList<>(cases); // Return a copy to prevent external modification
    }

    /**
     * Adds a new case to the store.
     */
    public void addCase(Case c) {
        if (c != null && !cases.contains(c)) {
            cases.add(c);
            saveCase(c);
        }
    }

    /**
     * Finds a case by its code.
     */
    public Optional<Case> findCaseByCode(String code) {
        return cases.stream()
            .filter(c -> c.getCode().equals(code))
            .findFirst();
    }

    /**
     * Retrieves all form templates.
     */
    public List<FormTemplate> getFormTemplates() {
        return new ArrayList<>(formTemplates); // Return a copy
    }

    /**
     * Adds a new form template to the store.
     */
    public void addFormTemplate(FormTemplate ft) {
        if (ft != null && !formTemplates.contains(ft)) {
            formTemplates.add(ft);
            saveFormTemplate(ft);
        }
    }

    /**
     * Finds a form template by its ID.
     */
    public Optional<FormTemplate> findFormTemplateById(int id) {
        return formTemplates.stream()
            .filter(ft -> ft.getId() == id)
            .findFirst();
    }
}

