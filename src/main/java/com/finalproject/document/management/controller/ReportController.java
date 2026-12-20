package com.finalproject.document.management.controller;

import com.finalproject.document.management.model.AuthorityNotification;
import com.finalproject.document.management.model.Report;
import com.finalproject.document.management.model.ReportStatus;
import com.finalproject.document.management.model.SagStatus;
import com.finalproject.document.management.repository.AuthorityRepository;
import com.finalproject.document.management.repository.interfaces.AuthorityNotificationRepository;
import com.finalproject.document.management.repository.interfaces.ReportRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/reports")
public class ReportController {

    private final ReportRepository reportRepository;
    private final AuthorityNotificationRepository authorityNotificationRepository;

    public ReportController(ReportRepository reportRepository, AuthorityRepository authorityRepository, AuthorityNotificationRepository authorityNotificationRepository) {
        this.reportRepository = reportRepository;
        this.authorityNotificationRepository = authorityNotificationRepository;
    }

    @GetMapping
    public String showReports(Model model) {

        List<Report> reports = reportRepository.findAll();

        // Collect report IDs
        List<Long> reportIds = reports.stream()
                .map(Report::getId)
                .toList();

        // Retrieve all notifications in one query
        List<AuthorityNotification> notifications =
                authorityNotificationRepository.findByReportId(reportIds);

        // Group notifications by report ID
        Map<Long, String> authorityNamesMap = notifications.stream()
                .filter(a -> a.getAuthorityDescription() != null)
                .collect(Collectors.groupingBy(
                        a -> a.getReport().getId(),
                        Collectors.mapping(
                                AuthorityNotification::getAuthorityDescription,
                                Collectors.collectingAndThen(
                                        Collectors.toSet(),
                                        names -> String.join(", ", names)
                                )
                        )
                ));

        // Assign authority names to reports
        for (Report report : reports) {
            report.setAuthorityNames(
                    authorityNamesMap.getOrDefault(report.getId(), "")
            );
        }

        model.addAttribute("reports", reports);

        return "reports";
    }

    @GetMapping("/new")
    public String newReport(Model model) {

        model.addAttribute("report", new Report());
        model.addAttribute("reportStatuses", ReportStatus.values());
        model.addAttribute("sagStatuses", SagStatus.values());
        model.addAttribute("authorities", authorityNotificationRepository.findAll());

        return "report-form";
    }



    @PostMapping("/save")
    public String saveReport(@ModelAttribute Report report) {

        report.setAuthorityNotifications(new ArrayList<>());

        reportRepository.save(report);

        return "redirect:/reports";
    }

    @PostMapping("/update")
    public String updateReport(@ModelAttribute Report report) {

        report.setAuthorityNotifications(new ArrayList<>());

        reportRepository.update(report);

        return "redirect:/reports";
    }


    @GetMapping("/edit/{id}")
    public String editReport(@PathVariable Long id, Model model) {

        Report report = reportRepository.findById(id);

        if (report == null) {
            return "redirect:/reports";
        }

        List<AuthorityNotification> authorityNotifications =
                authorityNotificationRepository.findByReportId(report.getId());

        System.out.println("Editing report ID: " + report.getId());
        System.out.println("Notifications found: " + authorityNotifications.size());

        model.addAttribute("report", report);
        model.addAttribute("authorityNotifications", authorityNotifications);
        model.addAttribute("sagStatuses", SagStatus.values());

        return "report-edit";
    }
}