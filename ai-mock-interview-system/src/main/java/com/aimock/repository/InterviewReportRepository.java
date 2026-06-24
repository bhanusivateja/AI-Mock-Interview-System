package com.aimock.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.aimock.model.InterviewReport;

public interface InterviewReportRepository
        extends JpaRepository<InterviewReport,Integer> {

}