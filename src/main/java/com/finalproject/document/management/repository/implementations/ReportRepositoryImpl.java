package com.finalproject.document.management.repository.implementations;

import com.finalproject.document.management.model.Report;
import com.finalproject.document.management.repository.interfaces.ReportRepository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
@Transactional
public class ReportRepositoryImpl implements ReportRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<Report> findAll() {
        return entityManager
                .createQuery("""
                SELECT DISTINCT r
                FROM Report r
                LEFT JOIN FETCH r.authorityInformedList
                ORDER BY r.id ASC
                """, Report.class)
                .getResultList();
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

        Report report = entityManager.find(Report.class, id);

        if (report != null) {
            report.getAuthorityInformedList().size();
        }

        return report;
    }
}