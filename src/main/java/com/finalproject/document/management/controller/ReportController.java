package com.finalproject.document.management.controller;

import com.finalproject.document.management.model.Report;
import com.finalproject.document.management.model.ReportStatus;
import com.finalproject.document.management.model.SagStatus;
import com.finalproject.document.management.repository.AuthorityRepository;
import com.finalproject.document.management.repository.interfaces.ReportRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@Controller
@RequestMapping("/reports")
public class ReportController {

    private final ReportRepository reportRepository;
    private final AuthorityRepository authorityRepository;

    public ReportController(ReportRepository reportRepository, AuthorityRepository authorityRepository) {
        this.reportRepository = reportRepository;
        this.authorityRepository = authorityRepository;
    }

    @GetMapping
    public String showReports(Model model) {
        model.addAttribute("reports", reportRepository.findAll());
        return "reports";
    }

    @GetMapping("/new")
    public String newReport(Model model) {

        model.addAttribute("report", new Report());
        model.addAttribute("reportStatuses", ReportStatus.values());
        model.addAttribute("sagStatuses", SagStatus.values());
        model.addAttribute("authorities", authorityRepository.findAll());

        return "report-form";
    }



    @PostMapping("/save")
    public String saveReport(@ModelAttribute Report report) {

        report.setAuthorityInformedList(new ArrayList<>());

        reportRepository.save(report);

        return "redirect:/reports";
    }

    @PostMapping("/update")
    public String updateReport(@ModelAttribute Report report) {

        report.setAuthorityInformedList(new ArrayList<>());

        reportRepository.update(report);

        return "redirect:/reports";
    }



    @GetMapping("/edit/{id}")
    public String editReport(@PathVariable Long id, Model model) {

        Report report = reportRepository.findById(id);

        if (report == null) {
            throw new IllegalArgumentException("Invalid report ID: " + id);
        }

        if (report.getAuthorityInformedList() == null) {
            report.setAuthorityInformedList(new ArrayList<>());
        }

        model.addAttribute("report", report);
        model.addAttribute("authorities", authorityRepository.findAll());
        model.addAttribute("sagStatuses", SagStatus.values());

        return "report-edit";
    }
}