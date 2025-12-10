package com.insuranceform.controller;

import com.insuranceform.model.Case;
import com.insuranceform.model.DataStore;
import com.insuranceform.model.enums.CaseStatus;

import java.util.List;
import java.util.Optional;

/**
 * Controller for managing Case-related operations.
 * Handles business logic for creating, updating, and querying cases.
 */
public class CaseController {
    private DataStore dataStore;

    public CaseController() {
        this.dataStore = DataStore.getInstance();
    }

    /**
     * Creates a new case with the provided information.
     */
    public Case createCase(int id, String code, String firstName, String lastName, String email) {
        Case newCase = new Case(id, code, firstName, lastName, email);
        dataStore.addCase(newCase);
        return newCase;
    }

    /**
     * Finds a case by its code.
     */
    public Optional<Case> findCaseByCode(String code) {
        return dataStore.findCaseByCode(code);
    }

    /**
     * Gets all cases.
     */
    public List<Case> getAllCases() {
        return dataStore.getCases();
    }

    /**
     * Updates the status of a case.
     */
    public void updateCaseStatus(Case caseObj, CaseStatus newStatus) {
        if (caseObj != null) {
            caseObj.setStatus(newStatus);
            dataStore.saveCase(caseObj);
        }
    }

    /**
     * Marks all questions in a case as seen.
     */
    public void markQuestionsSeen(Case caseObj) {
        if (caseObj != null) {
            caseObj.markAllQuestionsSeen();
            dataStore.saveCase(caseObj);
        }
    }
}

