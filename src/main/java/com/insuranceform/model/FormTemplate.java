package com.insuranceform.model;

import com.insuranceform.model.enums.QuestionType;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a reusable, preset definition for a form.
 * Manages its associated QuestionTemplates and serves as a blueprint for creating Forms.
 */
public class FormTemplate {
    private int id;
    private String name;
    private List<QuestionTemplate> questions;

    public FormTemplate(int id, String name) {
        this.id = id;
        this.name = name;
        this.questions = new ArrayList<>();
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<QuestionTemplate> getQuestions() {
        return questions;
    }

    /**
     * Adds an existing QuestionTemplate to this FormTemplate.
     */
    public void addQuestionTemplate(QuestionTemplate question) {
        if (question != null && !questions.contains(question)) {
            questions.add(question);
        }
    }

    /**
     * Creates and adds a new QuestionTemplate to this FormTemplate.
     */
    public QuestionTemplate createQuestionTemplate(String label, QuestionType type, 
                                                   boolean required, List<String> options) {
        // Generate ID (in a real system, this would come from a proper ID generator)
        int newId = questions.size() + 1;
        QuestionTemplate newQuestion = new QuestionTemplate(newId, label, type, required, options);
        questions.add(newQuestion);
        return newQuestion;
    }

    public void setName(String name) {
        this.name = name;
    }
}

