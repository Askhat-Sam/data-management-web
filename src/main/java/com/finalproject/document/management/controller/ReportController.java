package com.finalproject.document.management.controller;

import com.finalproject.document.management.model.*;
import com.finalproject.document.management.repository.interfaces.AuthorityNotificationRepository;
import com.finalproject.document.management.repository.interfaces.IndicatorRepository;
import com.finalproject.document.management.repository.interfaces.ReportRepository;
import com.finalproject.document.management.repository.interfaces.SagMeetingReviewRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/reports")
public class ReportController {
    private final ReportRepository reportRepository;
    private final AuthorityNotificationRepository authorityNotificationRepository;
    private final SagMeetingReviewRepository sagMeetingReviewRepository;
    private final IndicatorRepository indicatorRepository;
    private static final Logger LOGGER =
            Logger.getLogger(ReportController.class.getName());

    public ReportController(ReportRepository reportRepository, AuthorityNotificationRepository authorityNotificationRepository, SagMeetingReviewRepository sagMeetingReviewRepository, IndicatorRepository indicatorRepository) {
        this.reportRepository = reportRepository;
        this.authorityNotificationRepository = authorityNotificationRepository;
        this.sagMeetingReviewRepository = sagMeetingReviewRepository;
        this.indicatorRepository = indicatorRepository;
    }

    @GetMapping
    public String showReports(Model model) {

        LOGGER.info("Request all report from DB");
        List<Report> reports = reportRepository.findAll();
        LOGGER.info("Request all report from DB has been received");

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
        LOGGER.info("Request all sag reviews from DB");
        List<SagMeetingReview> sagReviews =
                sagMeetingReviewRepository.findByReportIds(reportIds);
        LOGGER.info("Request all sag reviews from DB has been received");

        model.addAttribute("sagReviews", sagReviews);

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

    @PostMapping("/saveSAGReview")
    public String saveSAGReview(
            @ModelAttribute SagMeetingReview sagReview,
            @RequestParam Long reportId) {

        Report report = reportRepository.findById(reportId);

        if (report == null) {
            return "redirect:/reports";
        }

        sagReview.setReport(report);

        if (sagReview.getId() == null) {
            sagMeetingReviewRepository.save(sagReview);
        } else {
            sagMeetingReviewRepository.update(sagReview);
        }

        return "redirect:/reports/edit/" + reportId;
    }

    @PostMapping("/update")
    public String updateReport(@ModelAttribute Report report) {

//        report.setAuthorityNotifications(new ArrayList<>());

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

        List<SagMeetingReview> sagReviews =
                sagMeetingReviewRepository.findByReportId(report.getId());

        System.out.println("Editing report ID: " + report.getId());
        System.out.println("Notifications found: " + authorityNotifications.size());
        System.out.println("SAG reviews found: " + sagReviews.size());

        model.addAttribute("report", report);
        model.addAttribute("authorityNotifications", authorityNotifications);
        model.addAttribute("sagReviews", sagReviews);
        model.addAttribute("sagStatuses", SagStatus.values());
        model.addAttribute("reportStatuses", ReportStatus.values());
        model.addAttribute("reportTypes", ReportType.values());
        model.addAttribute("indicators",indicatorRepository.findIndicatorsByReportId(report.getId()));

        return "report-edit";
    }

    @PostMapping("delete/{id}")
    public String deleteReport(@PathVariable Long id){
        reportRepository.delete(id);
        return "redirect:/reports";
    }

}