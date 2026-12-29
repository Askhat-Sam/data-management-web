package com.finalproject.document.management.repository.interfaces;

import com.finalproject.document.management.model.Investigation;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface InvestigationRepository {
    List<Investigation> findAll();
    Investigation save(Investigation investigation);

    Investigation update(Investigation investigation);

    Investigation findById(Long id);

    Optional<Investigation> findByIdWithReport(Long id);

    Optional<Investigation> findByIdWithRecommendations(Long id);

    boolean existsByReportId(Long id);
}
