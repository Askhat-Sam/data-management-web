package com.finalproject.document.management.repository.interfaces;

import com.finalproject.document.management.model.Recommendation;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RecommendationRepository {
    List<Recommendation> findAll();
    Recommendation save(Recommendation recommendation);

    Recommendation update(Recommendation recommendation);

    Recommendation findById(Long id);

    Optional<Recommendation> findByIdWithReport(Long id);

    Optional<Recommendation> findByIdWithInvestigation(Long id);
}
