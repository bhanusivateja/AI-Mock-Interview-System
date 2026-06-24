package com.aimock.controller;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class InterviewController {

    public static List<String> userAnswers;

    @PostMapping("/submitInterview")
    public String submitInterview(@RequestBody List<String> answers) {

        userAnswers = answers;

        System.out.println("========== USER ANSWERS ==========");

        for(String answer : answers) {

            System.out.println(answer);

            System.out.println("-------------------------");

        }

        return "Interview Submitted Successfully";

    }

}