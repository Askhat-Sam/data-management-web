package com.finalproject.document.management.repository.interfaces;

import com.finalproject.document.management.model.Report;
import com.finalproject.document.management.model.SagMeetingReview;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface ReportRepository {

    // Retrieve all reports, newest first
    List<Report> findAll();
    Report save(Report report);

    Report update(Report report);

    Report findById(Long id);

    void delete(Long id);
}
