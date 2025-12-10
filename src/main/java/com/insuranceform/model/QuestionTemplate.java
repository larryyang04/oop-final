package com.insuranceform.model;

import com.insuranceform.model.enums.QuestionType;
import java.util.List;

/**
 * Represents a reusable template for a question within a FormTemplate.
 * Describes the shape and requirements of a question.
 */
public class QuestionTemplate {
    private int id;
    private String label;
    private QuestionType type;
    private boolean required;
    private List<String> options;

    public QuestionTemplate(int id, String label, QuestionType type, boolean required, List<String> options) {
        this.id = id;
        this.label = label;
        this.type = type;
        this.required = required;
        this.options = options;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getLabel() {
        return label;
    }

    public QuestionType getType() {
        return type;
    }

    public boolean isRequired() {
        return required;
    }

    public List<String> getOptions() {
        return options;
    }

    // Setters (if needed for modifications)
    public void setLabel(String label) {
        this.label = label;
    }

    public void setRequired(boolean required) {
        this.required = required;
    }

    public void setOptions(List<String> options) {
        this.options = options;
    }
}

