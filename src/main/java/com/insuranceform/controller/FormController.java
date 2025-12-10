package com.insuranceform.controller;

import com.insuranceform.model.*;
import com.insuranceform.model.enums.QuestionType;
import com.insuranceform.model.enums.CaseStatus;
import java.util.List;

/**
 * Controller for managing Form and FormTemplate operations.
 * Handles business logic for creating forms, adding questions, and managing templates.
 */
public class FormController {
    private DataStore dataStore;

    public FormController() {
        this.dataStore = DataStore.getInstance();
    }

    /**
     * Creates a new form template.
     */
    public FormTemplate createFormTemplate(int id, String name) {
        FormTemplate template = new FormTemplate(id, name);
        dataStore.addFormTemplate(template);
        return template;
    }

    /**
     * Creates a form for a case based on a form template.
     */
    public Form createFormFromTemplate(Case caseObj, FormTemplate template) {
        if (caseObj == null || template == null) {
            return null;
        }

        int formId = caseObj.getId(); // Use case ID as form ID
        Form form = new Form(formId, template);
        caseObj.setForm(form);
        
        dataStore.saveCase(caseObj);
        return form;
    }

    /**
     * Adds a new question to an existing form.
     */
    public QuestionInstance addQuestionToForm(Case caseObj, String label, QuestionType type, 
                                             boolean required, List<String> options) {
        if (caseObj == null || caseObj.getForm() == null) {
            return null;
        }

        QuestionInstance newQuestion = caseObj.getForm().addQuestion(label, type, required, options);
        dataStore.saveCase(caseObj);
        return newQuestion;
    }

    /**
     * Gets all form templates.
     */
    public List<FormTemplate> getAllFormTemplates() {
        return dataStore.getFormTemplates();
    }

    /**
     * Finds a form template by ID.
     */
    public FormTemplate findFormTemplateById(int id) {
        return dataStore.findFormTemplateById(id).orElse(null);
    }

    /**
     * Adds a question template to a form template.
     */
    public void addQuestionToTemplate(FormTemplate template, String label, QuestionType type, 
                                     boolean required, List<String> options) {
        if (template != null) {
            template.createQuestionTemplate(label, type, required, options);
            dataStore.saveFormTemplate(template);
        }
    }
}

