package com.aimock.controller;

import com.aimock.service.QuestionService;
import com.aimock.service.ResumeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin("*")
public class QuestionController {

    @Autowired
    private ResumeService resumeService;

    @Autowired
    private QuestionService questionService;

    @GetMapping("/questions")
    public String getQuestions() {

        try {

            String skills = resumeService.getExtractedSkills();

            return questionService.generateQuestions(skills);

        }

        catch (Exception e) {

            return "Error generating questions";

        }

    }
}