package com.finalproject.document.management.repository.interfaces;

import com.finalproject.document.management.model.Indicator;
import com.finalproject.document.management.model.Recommendation;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface IndicatorRepository {
    List<Indicator> findAll();
    Indicator save(Indicator indicator);

    Indicator update(Indicator indicator);

    Indicator findById(Long id);

    List<Indicator> findIndicatorsByReportId(Long id);

    void delete(Indicator indicator);

    void saveSelection(Long reportId, List<String> indicatorGroups, List<String> indicatorNames);
}
