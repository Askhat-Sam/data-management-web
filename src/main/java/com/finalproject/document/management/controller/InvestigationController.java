package com.finalproject.document.management.controller;

import com.finalproject.document.management.model.*;
import com.finalproject.document.management.repository.interfaces.InvestigationRepository;
import com.finalproject.document.management.repository.interfaces.ReportRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.logging.Logger;

@Controller
@RequestMapping("investigations")
public class InvestigationController {
    private final InvestigationRepository investigationRepository;
    private final ReportRepository reportRepository;

    private static final Logger LOGGER =
            Logger.getLogger(InvestigationController.class.getName());

    public InvestigationController(InvestigationRepository investigationRepository, ReportRepository reportRepository) {
        this.investigationRepository = investigationRepository;
        this.reportRepository = reportRepository;
    }

    @GetMapping
    public String showInvestigations(Model model) {
        model.addAttribute("investigations", investigationRepository.findAll());
        return "investigations";
    }

    @PostMapping("/save")
    @Transactional
    public String saveInvestigation(
            @ModelAttribute Investigation investigation,
            @RequestParam("report.id") Long reportId,
            RedirectAttributes redirectAttributes) {

        Report report = reportRepository.findById(reportId);

        if (report == null) {
            throw new IllegalArgumentException("Report not found: " + reportId);
        }

        // Check whether the report is already linked to an investigation
        if (report.getInvestigationId() != null) {
            redirectAttributes.addFlashAttribute(
                    "errorMessage",
                    "This report is already linked to investigation ID: "
                            + report.getInvestigationId()
            );

            return "redirect:/reports";
        }

        investigation.setReport(report);

        Investigation savedInvestigation =
                investigationRepository.save(investigation);

        report.setInvestigationId(savedInvestigation.getId());

        reportRepository.save(report);

        redirectAttributes.addFlashAttribute(
                "successMessage",
                "Investigation " + savedInvestigation.getId()
                        + " was successfully created."
        );

        return "redirect:/reports";
    }


    @PostMapping("/update")
    public String updateInvestigation(
            @ModelAttribute Investigation investigation) {

        Investigation existing = investigationRepository
                .findByIdWithReport(investigation.getId())
                .orElseThrow(() -> new RuntimeException(
                        "Investigation not found: " + investigation.getId()
                ));

        // Update Investigation fields only
        existing.setInvestigationStage(
                investigation.getInvestigationStage()
        );

        existing.setResponsible(
                investigation.getResponsible()
        );

        existing.setClosureDate(
                investigation.getClosureDate()
        );

        // Preserve the existing Report relationship
        investigationRepository.update(existing);

        return "redirect:/investigations";
    }


    @GetMapping("/edit/{id}")
    public String editInvestigation(@PathVariable Long id, Model model) {

        Investigation investigation = investigationRepository
                .findByIdWithRecommendations(id)
                .orElseThrow(() -> new RuntimeException(
                        "Investigation not found: " + id
                ));

        model.addAttribute("investigation", investigation);
        model.addAttribute("investigationStages", InvestigationStage.values());
        model.addAttribute("recommendations", investigation.getRecommendationList());

        return "investigation-edit";
    }
}
