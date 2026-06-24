package com.aimock.service;

import org.springframework.stereotype.Service;

@Service
public class QuestionService {

    public String generateQuestions(String skills) {

        String questions = "";

        if(skills.contains("Java")) {

            questions += "1. Explain OOP concepts in Java.\n";
            questions += "2. Difference between Array and ArrayList?\n\n";

        }

        if(skills.contains("Spring Boot")) {

            questions += "3. What is Spring Boot?\n";
            questions += "4. Explain Dependency Injection.\n\n";

        }

        if(skills.contains("MySQL")) {

            questions += "5. What is Primary Key?\n";
            questions += "6. Difference between DELETE and TRUNCATE?\n\n";

        }

        if(skills.contains("Python")) {

            questions += "7. What are Lists and Tuples?\n";
            questions += "8. Explain Python decorators.\n\n";

        }

        if(skills.contains("Machine Learning")) {

            questions += "9. What is Overfitting?\n";
            questions += "10. Difference between Classification and Regression?\n\n";

        }

        return questions;
    }
}