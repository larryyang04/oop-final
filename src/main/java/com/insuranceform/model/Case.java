package com.insuranceform.model;

import com.insuranceform.model.enums.CaseStatus;
import java.util.List;

/**
 * Represents a specific customer case in the insurance system.
 * Holds customer information, status, and associated Form.
 */
public class Case {
    private int id;
    private String code;
    private CaseStatus status;
    private String firstName;
    private String lastName;
    private String email;
    private Form form;
    private int lastSeenRevision; // Last revision number that was seen/processed

    public Case(int id, String code, String firstName, String lastName, String email) {
        this.id = id;
        this.code = code;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.status = CaseStatus.OPEN;
        this.lastSeenRevision = 0;
        // Form will be set separately or created from a template
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getCode() {
        return code;
    }

    public CaseStatus getStatus() {
        return status;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    public Form getForm() {
        return form;
    }

    public int getLastSeenRevision() {
        return lastSeenRevision;
    }

    // Setters
    public void setStatus(CaseStatus status) {
        this.status = status;
    }

    public void setForm(Form form) {
        this.form = form;
    }

    public void setLastSeenRevision(int lastSeenRevision) {
        this.lastSeenRevision = lastSeenRevision;
    }

    /**
     * Returns the customer's display name (first + last name).
     */
    public String getCustomerDisplayName() {
        return firstName + " " + lastName;
    }

    /**
     * Gets all questions added since the last seen revision.
     */
    public List<QuestionInstance> getNewQuestions() {
        if (form == null) {
            return List.of();
        }
        return form.getQuestionsSinceRevision(lastSeenRevision);
    }

    /**
     * Marks all current questions as seen by updating lastSeenRevision.
     */
    public void markAllQuestionsSeen() {
        if (form != null) {
            lastSeenRevision = form.getCurrentRevision();
        }
    }

    /**
     * Checks if the case is currently open.
     */
    public boolean isOpen() {
        return status == CaseStatus.OPEN;
    }
}

