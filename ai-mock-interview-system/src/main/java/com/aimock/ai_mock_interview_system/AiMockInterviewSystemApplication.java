package com.aimock.ai_mock_interview_system;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@ComponentScan("com.aimock")
@EnableJpaRepositories({
        "com.aimock.repository",
        "com.aimock.ai_mock_interview_system"
})
@EntityScan({
        "com.aimock.model",
        "com.aimock.ai_mock_interview_system"
})
public class AiMockInterviewSystemApplication {

    public static void main(String[] args) {

        SpringApplication.run(
                AiMockInterviewSystemApplication.class,
                args);

    }

}