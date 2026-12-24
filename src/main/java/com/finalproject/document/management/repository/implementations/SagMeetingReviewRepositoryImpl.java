
package com.finalproject.document.management.repository.implementations;

import com.finalproject.document.management.model.SagMeetingReview;
import com.finalproject.document.management.repository.interfaces.SagMeetingReviewRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Transactional
@Repository
public class SagMeetingReviewRepositoryImpl implements SagMeetingReviewRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<SagMeetingReview> findAll() {
        return entityManager.createQuery("""
                SELECT s
                FROM SagMeetingReview s
                ORDER BY s.id ASC
                """, SagMeetingReview.class)
                .getResultList();
    }

    @Override
    public SagMeetingReview save(SagMeetingReview sagMeetingReview) {
        entityManager.persist(sagMeetingReview);
        return sagMeetingReview;
    }

    @Override
    public SagMeetingReview update(SagMeetingReview sagMeetingReview) {
        return entityManager.merge(sagMeetingReview);
    }

    @Override
    public List<SagMeetingReview> findByReportId(Long reportId) {
        return entityManager.createQuery("""
                SELECT s
                FROM SagMeetingReview s
                WHERE s.report.id = :reportId
                ORDER BY s.sagDate DESC, s.id DESC
                """, SagMeetingReview.class)
                .setParameter("reportId", reportId)
                .getResultList();
    }

    @Override
    public List<SagMeetingReview> findByReportIds(List<Long> reportIds) {

        if (reportIds == null || reportIds.isEmpty()) {
            return new ArrayList<>();
        }

        return entityManager.createQuery("""
            SELECT s
            FROM SagMeetingReview s
            WHERE s.report.id IN :reportIds
            ORDER BY s.report.id ASC, s.sagDate DESC
            """, SagMeetingReview.class)
                .setParameter("reportIds", reportIds)
                .getResultList();
    }
}
