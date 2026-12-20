package com.finalproject.document.management.repository.implementations;

import com.finalproject.document.management.model.AuthorityNotification;
import com.finalproject.document.management.repository.interfaces.AuthorityNotificationRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.util.Collections;
import java.util.List;

@Transactional
@Repository
public class AuthorityNotificationRepositoryImpl implements AuthorityNotificationRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<AuthorityNotification> findAll() {
        return entityManager
                .createQuery("""
                    SELECT a
                    FROM AuthorityNotification a
                    ORDER BY a.id ASC
                    """, AuthorityNotification.class)
                .getResultList();
    }

    @Override
    public AuthorityNotification save(AuthorityNotification authorityNotification) {
        entityManager.persist(authorityNotification);
        return authorityNotification;
    }

    @Override
    public AuthorityNotification update(AuthorityNotification authorityNotification) {
        return entityManager.merge(authorityNotification);
    }

    @Override
    public AuthorityNotification findById(Long id) {
        return entityManager.find(AuthorityNotification.class, id);
    }

    @Override
    public List<AuthorityNotification> findByReportId(Long reportId) {

        return entityManager.createQuery("""
            SELECT a
            FROM AuthorityNotification a
            WHERE a.report.id = :reportId
            ORDER BY a.id ASC
            """, AuthorityNotification.class)
                .setParameter("reportId", reportId)
                .getResultList();
    }

    @Override
    public List<AuthorityNotification> findByReportId(List<Long> reportIds) {

        if (reportIds == null || reportIds.isEmpty()) {
            return Collections.emptyList();
        }

        return entityManager.createQuery("""
            SELECT a
            FROM AuthorityNotification a
            WHERE a.report.id IN :reportIds
            ORDER BY a.id ASC
            """, AuthorityNotification.class)
                .setParameter("reportIds", reportIds)
                .getResultList();
    }
}