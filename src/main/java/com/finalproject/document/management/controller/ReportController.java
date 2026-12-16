package com.finalproject.document.management.controller;

import com.finalproject.document.management.model.Report;
import com.finalproject.document.management.model.ReportStatus;
import com.finalproject.document.management.repository.AuthorityRepository;
import com.finalproject.document.management.repository.ReportRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/reports")
public class ReportController {

    private final ReportRepository reportRepository;
    private final AuthorityRepository authorityRepository;

    public ReportController(ReportRepository reportRepository, AuthorityRepository authorityRepository) {
        this.reportRepository = reportRepository;
        this.authorityRepository = authorityRepository;
    }

    @GetMapping("/new")
    public String showForm(Model model) {

        model.addAttribute("report", new Report());
        model.addAttribute("reportStatuses",
                ReportStatus.values());

        model.addAttribute("authorities",
                authorityRepository.findAll());

        return "report-form";
    }

    @PostMapping("/save")
    public String saveReport(@ModelAttribute Report report) {

        reportRepository.save(report);

        return "redirect:/reports";
    }

    @GetMapping
    public String showReports(Model model) {
        model.addAttribute("reports", reportRepository.findAll());
        return "reports";
    }
}