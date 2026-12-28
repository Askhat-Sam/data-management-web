
package com.finalproject.document.management.controller;

import com.finalproject.document.management.model.Investigation;
import com.finalproject.document.management.model.Recommendation;
import com.finalproject.document.management.repository.interfaces.InvestigationRepository;

import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.sql.Date;
import java.time.LocalDate;

@Controller
@RequestMapping("/recommendations")
public class RecommendationController {

    private final EntityManager entityManager;
    private final InvestigationRepository investigationRepository;

    public RecommendationController(
            EntityManager entityManager,
            InvestigationRepository investigationRepository) {

        this.entityManager = entityManager;
        this.investigationRepository = investigationRepository;
    }

    @PostMapping("/save")
    @Transactional
    public String saveRecommendation(
            @RequestParam Long investigationId,
            @RequestParam String recommendationNumber,
            @RequestParam(required = false) String responsibleDepartment,
            @RequestParam(required = false) String responsibleStaff,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String closureDate,
            @RequestParam(required = false) String recommendationDescription,
            RedirectAttributes redirectAttributes) {

        // Retrieve existing investigation
        Investigation investigation = investigationRepository
                .findByIdWithReport(investigationId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Investigation not found: " + investigationId
                ));

        // Create new recommendation
        Recommendation recommendation = new Recommendation();

        // Establish relationship with investigation
        recommendation.setInvestigation(investigation);

        // Populate recommendation fields
        recommendation.setRecommendationNumber(recommendationNumber);
        recommendation.setResponsibleDepartment(responsibleDepartment);
        recommendation.setResponsibleStaff(responsibleStaff);
        recommendation.setStatus(status);
        recommendation.setRecommendationDescription(recommendationDescription);

        // Convert closure date
        recommendation.setClosureDate(
                closureDate == null || closureDate.isBlank()
                        ? null
                        : Date.valueOf(LocalDate.parse(closureDate))
        );

        // Save recommendation
        entityManager.persist(recommendation);

        redirectAttributes.addFlashAttribute(
                "successMessage",
                "Recommendation successfully created."
        );

        return "redirect:/investigations/edit/" + investigationId;
    }

    @PostMapping("/update")
    @Transactional
    public String updateRecommendation(
            @RequestParam Long id,
            @RequestParam Long investigationId,
            @RequestParam String recommendationNumber,
            @RequestParam(required = false) String responsibleDepartment,
            @RequestParam(required = false) String responsibleStaff,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String closureDate,
            @RequestParam(required = false) String recommendationDescription,
            RedirectAttributes redirectAttributes) {

        Recommendation recommendation = entityManager.find(
                Recommendation.class, id);

        if (recommendation == null) {
            throw new IllegalArgumentException(
                    "Recommendation not found: " + id);
        }

        recommendation.setRecommendationNumber(recommendationNumber);
        recommendation.setResponsibleDepartment(responsibleDepartment);
        recommendation.setResponsibleStaff(responsibleStaff);
        recommendation.setStatus(status);
        recommendation.setRecommendationDescription(recommendationDescription);

        recommendation.setClosureDate(
                closureDate == null || closureDate.isBlank()
                        ? null
                        : Date.valueOf(LocalDate.parse(closureDate))
        );

        redirectAttributes.addFlashAttribute(
                "successMessage",
                "Recommendation successfully updated."
        );

        return "redirect:/investigations/edit/" + investigationId;
    }
}
