package com.insuranceform.model;

import com.insuranceform.model.enums.QuestionType;
import java.util.List;

/**
 * Represents a concrete, answerable question instance within a Form.
 * Holds the current answer value for a specific question in a specific case.
 */
public class QuestionInstance {
    private int id;
    private String label;
    private QuestionType type;
    private boolean required;
    private List<String> options;
    private String answer;  // The user's answer (nullable)
    private int introducedRevision; // The revision when this question was introduced

    public QuestionInstance(int id, String label, QuestionType type, boolean required, 
                           List<String> options, int introducedRevision, String answer) {
        this.id = id;
        this.label = label;
        this.type = type;
        this.required = required;
        this.options = options;
        this.introducedRevision = introducedRevision;
        this.answer = answer;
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

    public String getAnswerValue() {
        return answer;
    }

    public int getIntroducedRevision() {
        return introducedRevision;
    }

    // Setters
    public void setAnswerValue(String value) {
        this.answer = value;
    }

    public void clearAnswer() {
        this.answer = null;
    }

    public boolean isAnswered() {
        return answer != null && !answer.trim().isEmpty();
    }
}

