package com.insuranceform;

import com.insuranceform.controller.CaseController;
import com.insuranceform.controller.FormController;
import com.insuranceform.controller.QuestionController;
import com.insuranceform.model.Case;
import com.insuranceform.model.DataStore;
import com.insuranceform.model.Form;
import com.insuranceform.model.FormTemplate;
import com.insuranceform.model.enums.QuestionType;
import com.insuranceform.view.CaseView;
import com.insuranceform.view.FormView;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        System.out.println("Insurance Trucking Mngmt System");
        System.out.println("================================\n");

        DataStore dataStore = DataStore.getInstance();
        dataStore.loadFromDisk();

        CaseController caseController = new CaseController();
        FormController formController = new FormController();
        QuestionController questionController = new QuestionController();

        CaseView caseView = new CaseView();
        FormView formView = new FormView();

        FormTemplate truckInsuranceTemplate = formController.createFormTemplate(
            1, 
            "Truck Insurance Application"
        );
        
        formController.addQuestionToTemplate(
            truckInsuranceTemplate,
            "Ex Q #1?",
            QuestionType.MULTIPLE_CHOICE,
            true,
            Arrays.asList("w", "x", "y", "z")
        );
        
        formController.addQuestionToTemplate(
            truckInsuranceTemplate,
            "Ex open ended Q?",
            QuestionType.TEXT,
            true,
            null
        );

        // test display
        formView.displayFormTemplate(truckInsuranceTemplate);

        Case case1 = caseController.createCase(
            1,
            "CASE-1",
            "James",
            "Hou",
            "jh@gmail.com"
        );

        Form form1 = formController.createFormFromTemplate(case1, truckInsuranceTemplate);
        caseView.displayCase(case1);
        formView.displayForm(form1);

//add new q
        System.out.println("\n--- Adding new question to form dynamically ---");
        formController.addQuestionToForm(
            case1,
            "Ex Q #2?",
            QuestionType.NUMBER,
            false,
            null
        );
        formView.displayForm(form1);

        System.out.println("\n--- Answering questions ---");
        questionController.answerQuestion(case1, 1, "Pickup");
        questionController.answerQuestion(case1, 2, "1HGBH41JXMN109186");
        questionController.answerQuestion(case1, 3, "15000");
        
        formView.displayForm(form1);

        System.out.println("\nForm complete.");
    }
}

