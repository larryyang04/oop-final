package com.insuranceform.model;

import com.insuranceform.model.enums.QuestionType;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Represents a concrete instance of a form for a specific Case.
 * Manages QuestionInstances, tracks revisions, and handles dynamic question addition.
 */
public class Form {
    private int id;
    private int currentRevision;
    private List<QuestionInstance> questions;
    private Set<QuestionInstance> mostRecentQuestions; // Questions added in the current revision

    public Form(int id) {
        this.id = id;
        this.currentRevision = 0;
        this.questions = new ArrayList<>();
        this.mostRecentQuestions = new HashSet<>();
    }

    /**
     * Constructor that creates a Form from a FormTemplate.
     * Initializes questions based on the template's QuestionTemplates.
     */
    public Form(int id, FormTemplate formTemplate) {
        this(id);
        if (formTemplate != null) {
            // Create QuestionInstances from QuestionTemplates
            for (QuestionTemplate template : formTemplate.getQuestions()) {
                QuestionInstance instance = new QuestionInstance(
                    template.getId(),
                    template.getLabel(),
                    template.getType(),
                    template.isRequired(),
                    template.getOptions(),
                    currentRevision,
                    null // No answer yet
                );
                questions.add(instance);
                mostRecentQuestions.add(instance);
            }
        }
    }

    // Getters
    public int getId() {
        return id;
    }

    public int getCurrentRevision() {
        return currentRevision;
    }

    public List<QuestionInstance> getQuestions() {
        return questions;
    }

    public Set<QuestionInstance> getMostRecentQuestions() {
        return mostRecentQuestions;
    }

    /**
     * Adds a new question instance to the form.
     * Increments revision and clears mostRecentQuestions, then adds the new question.
     */
    public QuestionInstance addQuestion(String label, QuestionType type, boolean required, 
                                       List<String> options) {
        // Clear the set and increment revision for new questions
        mostRecentQuestions.clear();
        currentRevision++;
        
        // Generate ID for new question
        int newId = questions.size() + 1;
        
        QuestionInstance newQuestion = new QuestionInstance(
            newId,
            label,
            type,
            required,
            options,
            currentRevision,
            null
        );
        
        questions.add(newQuestion);
        mostRecentQuestions.add(newQuestion);
        
        return newQuestion;
    }

    /**
     * Gets all questions added after a specific revision number.
     */
    public List<QuestionInstance> getQuestionsSinceRevision(int revision) {
        return questions.stream()
            .filter(q -> q.getIntroducedRevision() > revision)
            .collect(Collectors.toList());
    }

    /**
     * Finds a question instance by its ID.
     */
    public QuestionInstance findQuestionById(int questionId) {
        return questions.stream()
            .filter(q -> q.getId() == questionId)
            .findFirst()
            .orElse(null);
    }

    /**
     * Prints the filled form (for debugging/display purposes).
     */
    public void printFilledForm() {
        System.out.println("Form ID: " + id);
        System.out.println("Current Revision: " + currentRevision);
        System.out.println("Questions:");
        for (QuestionInstance q : questions) {
            System.out.println("  [" + q.getId() + "] " + q.getLabel() + 
                             (q.isRequired() ? " *" : "") + 
                             ": " + (q.getAnswerValue() != null ? q.getAnswerValue() : "(unanswered)"));
        }
    }
}

