package com.finalproject.document.management.repository.implementations;

import com.finalproject.document.management.model.Indicator;
import com.finalproject.document.management.model.Report;
import com.finalproject.document.management.model.SagMeetingReview;
import com.finalproject.document.management.repository.interfaces.IndicatorRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
@Transactional
public class IndicatorRepositoryImpl implements IndicatorRepository {
    @PersistenceContext
    private final EntityManager entityManager;

    public IndicatorRepositoryImpl(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    @Override
    public List<Indicator> findAll() {
        return entityManager.createQuery("""
                SELECT i
                FROM indicators i
                ORDER BY i.id ASC
                """, Indicator.class)
                .getResultList();
    }

    @Override
    public Indicator save(Indicator indicator) {
        entityManager.persist(indicator);
        return indicator;
    }

    @Override
    @Transactional
    public Indicator update(Indicator indicator) {
        return entityManager.merge(indicator);
    }

    @Override
    public Indicator findById(Long id) {
        return entityManager.find(Indicator.class, id);
    }

    @Override
    public List<Indicator> findIndicatorsByReportId(Long id) {
        return entityManager.createQuery(
                        "SELECT i FROM Indicator i " +
                                "WHERE i.report.id = :reportId " +
                                "ORDER BY i.id ASC",
                        Indicator.class)
                .setParameter("reportId", id)
                .getResultList();
    }

    @Override
    public void delete(Indicator indicator) {
        entityManager.remove(indicator);
    }

    @Override
    public void saveSelection(
            Long reportId,
            List<String> indicatorGroups,
            List<String> indicatorNames) {

        if (indicatorGroups.size() != indicatorNames.size()) {
            throw new IllegalArgumentException(
                    "Indicator group and name lists do not match.");
        }

        Report report = entityManager.find(Report.class, reportId);

        if (report == null) {
            throw new jakarta.persistence.EntityNotFoundException(
                    "Report not found: " + reportId);
        }

        for (int i = 0; i < indicatorGroups.size(); i++) {

            String group = indicatorGroups.get(i);
            String name = indicatorNames.get(i);

            Long existingCount = entityManager.createQuery(
                            "SELECT COUNT(i) FROM Indicator i " +
                                    "WHERE i.report.id = :reportId " +
                                    "AND i.indicatorGroup = :group " +
                                    "AND i.indicatorName = :name",
                            Long.class)
                    .setParameter("reportId", reportId)
                    .setParameter("group", group)
                    .setParameter("name", name)
                    .getSingleResult();

            if (existingCount > 0) {
                continue;
            }

            Indicator indicator = new Indicator();

            indicator.setReport(report);
            indicator.setIndicatorGroup(group);
            indicator.setIndicatorName(name);
            indicator.setIndicatorStatus("To be approved");
            indicator.setIndicatorComment("");

            entityManager.persist(indicator);
        }
    }
}
