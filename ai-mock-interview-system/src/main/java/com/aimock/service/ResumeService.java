package com.aimock.service;

import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;

@Service
public class ResumeService {

    private String extractedSkills;

    public String extractText(File file) throws IOException {

        PDDocument document = Loader.loadPDF(file);

        PDFTextStripper pdfStripper = new PDFTextStripper();

        String text = pdfStripper.getText(document);

        document.close();

        return text;
    }

    public String extractSkills(String text) {

        String skills = "";

        if (text.contains("Java"))
            skills += "Java ";

        if (text.contains("Spring Boot"))
            skills += "Spring Boot ";

        if (text.contains("MySQL"))
            skills += "MySQL ";

        if (text.contains("Python"))
            skills += "Python ";

        if (text.contains("Machine Learning"))
            skills += "Machine Learning ";

        extractedSkills = skills;

        return skills;
    }

    public String getExtractedSkills() {

        return extractedSkills;
    }

}