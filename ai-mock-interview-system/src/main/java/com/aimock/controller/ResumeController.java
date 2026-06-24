package com.aimock.controller;

import com.aimock.service.ResumeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;

@RestController
@CrossOrigin("*")
public class ResumeController {

    @Autowired
    private ResumeService resumeService;

    @PostMapping("/uploadResume")
    public String uploadResume(@RequestParam("file") MultipartFile file) {

        try {

            File uploadDir = new File(System.getProperty("user.dir"), "uploads");

            if (!uploadDir.exists()) {
                uploadDir.mkdirs();
            }

            File savedFile = new File(uploadDir, file.getOriginalFilename());

            file.transferTo(savedFile);

            String text = resumeService.extractText(savedFile);

            String skills = resumeService.extractSkills(text);

            System.out.println("========== SKILLS FOUND ==========");
            System.out.println(skills);

            return skills;

        } catch (Exception e) {

            e.printStackTrace();

            return "Upload Failed";
        }
    }
}