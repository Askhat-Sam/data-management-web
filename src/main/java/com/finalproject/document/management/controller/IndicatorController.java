
package com.finalproject.document.management.controller;

import com.finalproject.document.management.model.Indicator;
import com.finalproject.document.management.model.Report;

import com.finalproject.document.management.repository.interfaces.IndicatorRepository;
import com.finalproject.document.management.repository.interfaces.ReportRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/indicators")
public class IndicatorController {

    private final IndicatorRepository indicatorRepository;
    private final ReportRepository reportRepository;

    public IndicatorController(IndicatorRepository indicatorRepository, ReportRepository reportRepository) {
        this.indicatorRepository = indicatorRepository;
        this.reportRepository = reportRepository;
    }


    // CREATE INDICATOR
    @PostMapping("/save")
    @Transactional
    public String saveIndicator(
            @RequestParam Long reportId,
            @RequestParam String indicatorGroup,
            @RequestParam String indicatorName,
            @RequestParam(required = false) String indicatorStatus,
            @RequestParam(required = false) String indicatorComment) {

        Report report = reportRepository.findById(reportId);

        if (report == null) {
            throw new EntityNotFoundException(
                    "Report not found with ID: " + reportId);
        }

        Indicator indicator = new Indicator();

        indicator.setReport(report);
        indicator.setIndicatorGroup(indicatorGroup);
        indicator.setIndicatorName(indicatorName);
        indicator.setIndicatorStatus(indicatorStatus);
        indicator.setIndicatorComment(indicatorComment);

        indicatorRepository.save(indicator);

        return "redirect:/reports/edit/" + reportId;
    }

    // UPDATE INDICATOR
    @PostMapping("/update")
    @Transactional
    public String updateIndicator(
            @RequestParam Long id,
            @RequestParam Long reportId,
            @RequestParam String indicatorGroup,
            @RequestParam String indicatorName,
            @RequestParam(required = false) String indicatorStatus,
            @RequestParam(required = false) String indicatorComment) {

        Indicator indicator = indicatorRepository.findById(id);

        if (indicator == null) {
            throw new EntityNotFoundException(
                    "Indicator not found with ID: " + id);
        }

        if (indicator.getReport() == null
                || !indicator.getReport().getId().equals(reportId)) {
            throw new IllegalArgumentException(
                    "Indicator does not belong to this report.");
        }

        indicator.setIndicatorGroup(indicatorGroup);
        indicator.setIndicatorName(indicatorName);
        indicator.setIndicatorStatus(indicatorStatus);
        indicator.setIndicatorComment(indicatorComment);

        // EntityManager automatically updates the managed entity
        // when the transaction is committed.

        return "redirect:/reports/edit/" + reportId;
    }

    // SAVE MULTIPLE SELECTED INDICATORS
    @PostMapping("/save-selection")
    @Transactional
    public String saveIndicatorSelection(
            @RequestParam Long reportId,
            @RequestParam List<String> indicatorGroups,
            @RequestParam List<String> indicatorNames) {

        indicatorRepository.saveSelection(
                reportId,
                indicatorGroups,
                indicatorNames);

        return "redirect:/reports/edit/" + reportId;
    }

    // DELETE INDICATOR
    @GetMapping("/delete/{id}")
    @Transactional
    public String deleteIndicator(
            @PathVariable Long id,
            @RequestParam Long reportId) {

        Indicator indicator = indicatorRepository.findById(id);

        if (indicator == null) {
            throw new EntityNotFoundException(
                    "Indicator not found with ID: " + id);
        }

        if (indicator.getReport() == null
                || !indicator.getReport().getId().equals(reportId)) {
            throw new IllegalArgumentException(
                    "Indicator does not belong to this report.");
        }

        indicatorRepository.delete(indicator);

        return "redirect:/reports/edit/" + reportId;
    }
}
