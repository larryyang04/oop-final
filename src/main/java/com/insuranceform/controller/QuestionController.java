package com.insuranceform.controller;

import com.insuranceform.model.Case;
import com.insuranceform.model.QuestionInstance;
import com.insuranceform.model.DataStore;

import java.util.List;

/**
 * Controller for managing QuestionInstance operations.
 * Handles answering questions and retrieving question information.
 */
public class QuestionController {
    private DataStore dataStore;

    public QuestionController() {
        this.dataStore = DataStore.getInstance();
    }

    /**
     * Answers a question in a case's form.
     */
    public void answerQuestion(Case caseObj, int questionId, String answer) {
        if (caseObj == null || caseObj.getForm() == null) {
            return;
        }

        QuestionInstance question = caseObj.getForm().findQuestionById(questionId);
        if (question != null) {
            question.setAnswerValue(answer);
            dataStore.saveCase(caseObj);
        }
    }

    /**
     * Clears the answer for a question.
     */
    public void clearAnswer(Case caseObj, int questionId) {
        if (caseObj == null || caseObj.getForm() == null) {
            return;
        }

        QuestionInstance question = caseObj.getForm().findQuestionById(questionId);
        if (question != null) {
            question.clearAnswer();
            dataStore.saveCase(caseObj);
        }
    }

    /**
     * Gets all unanswered questions for a case.
     */
    public List<QuestionInstance> getUnansweredQuestions(Case caseObj) {
        if (caseObj == null || caseObj.getForm() == null) {
            return List.of();
        }

        return caseObj.getForm().getQuestions().stream()
            .filter(q -> !q.isAnswered())
            .toList();
    }

    /**
     * Gets all new questions (since last seen revision) for a case.
     */
    public List<QuestionInstance> getNewQuestions(Case caseObj) {
        if (caseObj == null) {
            return List.of();
        }
        return caseObj.getNewQuestions();
    }
}

