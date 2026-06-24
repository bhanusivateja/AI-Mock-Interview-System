package com.aimock.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.aimock.model.InterviewReport;
import com.aimock.repository.InterviewReportRepository;

@RestController
@CrossOrigin("*")
public class InterviewReportController {

    @Autowired
    private InterviewReportRepository repository;

    @PostMapping("/saveReport")
    public String saveReport(@RequestBody InterviewReport report) {

        repository.save(report);

        return "Report Saved Successfully";
    }

    @GetMapping("/getReports")
    public List<InterviewReport> getReports() {

        return repository.findAll();

    }

}