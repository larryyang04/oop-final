package com.insuranceform.view;

import com.insuranceform.model.Case;
import com.insuranceform.model.QuestionInstance;

import java.util.List;

/**
 * View class for displaying Case information to the user.
 * Handles presentation logic for cases.
 */
public class CaseView {
    
    /**
     * Displays basic case information.
     */
    public void displayCase(Case caseObj) {
        if (caseObj == null) {
            System.out.println("Case not found.");
            return;
        }

        System.out.println("=== Case Information ===");
        System.out.println("Code: " + caseObj.getCode());
        System.out.println("Customer: " + caseObj.getCustomerDisplayName());
        System.out.println("Email: " + caseObj.getEmail());
        System.out.println("Status: " + caseObj.getStatus());
        System.out.println("Open: " + caseObj.isOpen());
    }

    /**
     * Displays a list of cases.
     */
    public void displayCases(List<Case> cases) {
        System.out.println("=== All Cases ===");
        if (cases.isEmpty()) {
            System.out.println("No cases found.");
            return;
        }

        for (Case c : cases) {
            System.out.println("- [" + c.getCode() + "] " + c.getCustomerDisplayName() + 
                             " (" + c.getStatus() + ")");
        }
    }

    /**
     * Displays new questions for a case.
     */
    public void displayNewQuestions(Case caseObj, List<QuestionInstance> newQuestions) {
        System.out.println("=== New Questions for Case: " + caseObj.getCode() + " ===");
        if (newQuestions.isEmpty()) {
            System.out.println("No new questions.");
            return;
        }

        for (QuestionInstance q : newQuestions) {
            System.out.println("[" + q.getId() + "] " + q.getLabel() + 
                             (q.isRequired() ? " *" : ""));
        }
    }
}

