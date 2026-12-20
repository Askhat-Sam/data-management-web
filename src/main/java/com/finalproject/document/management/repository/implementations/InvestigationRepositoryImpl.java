package com.finalproject.document.management.repository.implementations;

import com.finalproject.document.management.model.Investigation;
import com.finalproject.document.management.model.Report;
import com.finalproject.document.management.repository.interfaces.InvestigationRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.util.List;
@Transactional
@Repository
public class InvestigationRepositoryImpl implements InvestigationRepository {
    @PersistenceContext
    private EntityManager entityManager;
    @Override
    public List<Investigation> findAll() {
        return entityManager
                .createQuery("""
                SELECT DISTINCT i
                FROM Investigation i
                JOIN FETCH i.report r
                LEFT JOIN FETCH r.authorityNotifications
                ORDER BY i.id ASC
                """, Investigation.class)
                .getResultList();
    }

    @Override
    public Investigation save(Investigation investigation) {
        return null;
    }

    @Override
    public Investigation update(Investigation investigation) {
        return null;
    }

    @Override
    public Investigation findById(Long id) {
        return null;
    }
}
