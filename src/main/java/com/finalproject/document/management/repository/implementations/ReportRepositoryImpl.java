package com.finalproject.document.management.repository.implementations;

import com.finalproject.document.management.model.Report;
import com.finalproject.document.management.model.SagMeetingReview;
import com.finalproject.document.management.repository.interfaces.ReportRepository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Repository
@Transactional
public class ReportRepositoryImpl implements ReportRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    @Transactional(readOnly = true)
    public List<Report> findAll() {

        long start = System.nanoTime();

        List<Report> reports = entityManager.createQuery("""
        SELECT r
        FROM Report r
        ORDER BY r.id ASC
        """, Report.class)
                .getResultList();

        long elapsed = (System.nanoTime() - start) / 1_000_000;

        System.out.println("Hibernate report query execution: "
                + elapsed + " ms");

        System.out.println("Reports retrieved: " + reports.size());

        return reports;
    }

    @Override
    public Report save(Report report) {
        entityManager.persist(report);
        return report;
    }

    @Override
    @Transactional
    public Report update(Report report) {
        if (report.getId() == null) {
            throw new IllegalArgumentException("Cannot update Report: ID is null");
        }

        return entityManager.merge(report);
    }

    @Override
    @Transactional(readOnly = true)
    public Report findById(Long id) {
        return entityManager.find(Report.class, id);
    }

    @Override
    public void delete(Long id) {

        Report report = entityManager.find(Report.class, id);

        if (report != null) {
            entityManager.remove(report);
        }
    }


}