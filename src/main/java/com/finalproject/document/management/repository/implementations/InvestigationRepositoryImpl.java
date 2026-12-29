package com.finalproject.document.management.repository.implementations;

import com.finalproject.document.management.model.Investigation;
import com.finalproject.document.management.repository.interfaces.InvestigationRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Transactional
@Repository
public class InvestigationRepositoryImpl implements InvestigationRepository {
    @PersistenceContext
    private EntityManager entityManager;

@Override
    public boolean existsByReportId(Long reportId) {

        Long count = entityManager.createQuery(
                        "SELECT COUNT(i) FROM Investigation i " +
                                "WHERE i.report.id = :reportId",
                        Long.class)
                .setParameter("reportId", reportId)
                .getSingleResult();

        return count > 0;
    }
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

            entityManager.persist(investigation);

            return investigation;
        }
    @Override
    public Investigation update(Investigation investigation) {
        return entityManager.merge(investigation);
    }

    @Override
    public Investigation findById(Long id) {
        return entityManager.find(Investigation.class, id);
    }

    @Override
    public Optional<Investigation> findByIdWithReport(Long id) {

        List<Investigation> results = entityManager
                .createQuery("""
                    SELECT i
                    FROM Investigation i
                    JOIN FETCH i.report
                    WHERE i.id = :id
                    """, Investigation.class)
                .setParameter("id", id)
                .getResultList();

        return results.stream().findFirst();
    }

    @Override
    public Optional<Investigation> findByIdWithRecommendations(Long id) {

        List<Investigation> results = entityManager.createQuery("""
            SELECT DISTINCT i
            FROM Investigation i
            JOIN FETCH i.report
            LEFT JOIN FETCH i.recommendationList
            WHERE i.id = :id
            """, Investigation.class)
                .setParameter("id", id)
                .getResultList();

        return results.stream().findFirst();
    }


}
