package com.aimock.controller;

import com.aimock.service.AnswerEvaluationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EvaluationController {

    @Autowired
    private AnswerEvaluationService answerEvaluationService;

    @GetMapping("/evaluate")
    public String evaluate() {

        StringBuilder report = new StringBuilder();

        int totalScore = 0;

        for(String answer : InterviewController.userAnswers) {

            int score =
                    answerEvaluationService.evaluateAnswer(answer);

            String feedback =
                    answerEvaluationService.getFeedback(score);

            report.append("Answer : ")
                    .append(answer)

                    .append("<br><br>Score : ")
                    .append(score)
                    .append("/10")

                    .append("<br><br>Feedback : ")
                    .append(feedback)

                    .append("<br><br>--------------------------------<br><br>");

            totalScore += score;

        }

        report.append("<h2>Overall Score : ")
                .append(totalScore)
                .append("</h2>");

        return report.toString();

    }

}