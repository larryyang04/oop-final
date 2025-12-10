package com.insuranceform.view;

import com.insuranceform.model.Form;
import com.insuranceform.model.FormTemplate;
import com.insuranceform.model.QuestionInstance;
import com.insuranceform.model.QuestionTemplate;

import java.util.List;

/**
 * View class for displaying Form and FormTemplate information.
 * Handles presentation logic for forms and templates.
 */
public class FormView {
    
    /**
     * Displays a form template.
     */
    public void displayFormTemplate(FormTemplate template) {
        if (template == null) {
            System.out.println("Form template not found.");
            return;
        }

        System.out.println("=== Form Template ===");
        System.out.println("ID: " + template.getId());
        System.out.println("Name: " + template.getName());
        System.out.println("Questions (" + template.getQuestions().size() + "):");
        
        for (QuestionTemplate q : template.getQuestions()) {
            System.out.println("  [" + q.getId() + "] " + q.getLabel() + 
                             " (" + q.getType() + ")" +
                             (q.isRequired() ? " *" : ""));
        }
    }

    /**
     * Displays a form with all its questions and answers.
     */
    public void displayForm(Form form) {
        if (form == null) {
            System.out.println("Form not found.");
            return;
        }

        System.out.println("=== Form ===");
        System.out.println("Form ID: " + form.getId());
        System.out.println("Current Revision: " + form.getCurrentRevision());
        System.out.println("Questions:");
        
        for (QuestionInstance q : form.getQuestions()) {
            String answerDisplay = q.isAnswered() ? q.getAnswerValue() : "(unanswered)";
            System.out.println("  [" + q.getId() + "] " + q.getLabel() + 
                             (q.isRequired() ? " *" : "") + 
                             ": " + answerDisplay);
        }
    }

    /**
     * Displays all form templates.
     */
    public void displayFormTemplates(List<FormTemplate> templates) {
        System.out.println("=== Form Templates ===");
        if (templates.isEmpty()) {
            System.out.println("No form templates found.");
            return;
        }

        for (FormTemplate t : templates) {
            System.out.println("- [" + t.getId() + "] " + t.getName() + 
                             " (" + t.getQuestions().size() + " questions)");
        }
    }
}

