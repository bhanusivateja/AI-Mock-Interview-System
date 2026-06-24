package com.aimock.service;

import org.springframework.stereotype.Service;

@Service
public class AnswerEvaluationService {

    public int evaluateAnswer(String answer) {

        answer = answer.toLowerCase();

        int score = 0;

        if(answer.contains("encapsulation"))
            score += 3;

        if(answer.contains("inheritance"))
            score += 3;

        if(answer.contains("polymorphism"))
            score += 2;

        if(answer.contains("abstraction"))
            score += 2;

        return score;
    }


    public String getFeedback(int score) {

        if(score >= 8)
            return "Excellent Answer";

        else if(score >= 5)
            return "Good Answer";

        else
            return "Need Improvement";

    }

}