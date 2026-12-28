
package com.finalproject.document.management.repository.implementations;

import com.finalproject.document.management.model.Recommendation;
import com.finalproject.document.management.repository.interfaces.RecommendationRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Transactional
@Repository
public class RecommendationRepositoryImpl implements RecommendationRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<Recommendation> findAll() {
        return entityManager.createQuery("""
                SELECT r
                FROM Recommendation r
                JOIN FETCH r.investigation i
                ORDER BY r.id ASC
                """, Recommendation.class)
                .getResultList();
    }

    @Override
    public Recommendation save(Recommendation recommendation) {
        entityManager.persist(recommendation);
        return recommendation;
    }

    @Override
    public Recommendation update(Recommendation recommendation) {
        return entityManager.merge(recommendation);
    }

    @Override
    public Recommendation findById(Long id) {
        return entityManager.find(Recommendation.class, id);
    }

    @Override
    public Optional<Recommendation> findByIdWithReport(Long id) {
        return Optional.empty();
    }

    @Override
    public Optional<Recommendation> findByIdWithInvestigation(Long id) {
        List<Recommendation> results = entityManager.createQuery("""
                SELECT r
                FROM Recommendation r
                JOIN FETCH r.investigation i
                WHERE r.id = :id
                """, Recommendation.class)
                .setParameter("id", id)
                .getResultList();

        return results.stream().findFirst();
    }
}
