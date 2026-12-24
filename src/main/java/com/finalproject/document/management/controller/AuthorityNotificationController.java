package com.finalproject.document.management.controller;

import com.finalproject.document.management.model.AuthorityNotification;
import com.finalproject.document.management.model.Report;
import com.finalproject.document.management.repository.interfaces.AuthorityNotificationRepository;
import com.finalproject.document.management.repository.interfaces.ReportRepository;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.logging.Logger;

@Controller
@RequestMapping("/authority-notifications")
public class AuthorityNotificationController {

    private final AuthorityNotificationRepository authorityNotificationRepository;
    private final ReportRepository reportRepository;

    private static final Logger LOGGER =
            Logger.getLogger(AuthorityNotificationController.class.getName());

    public AuthorityNotificationController(
            AuthorityNotificationRepository authorityNotificationRepository, ReportRepository reportRepository) {
        this.authorityNotificationRepository = authorityNotificationRepository;
        this.reportRepository = reportRepository;
    }

    // SAVE OR UPDATE NOTIFICATION
    @PostMapping("/save")
    public String saveNotification(
            @ModelAttribute AuthorityNotification notification,
            @RequestParam Long reportId) {

        System.out.println("ID: " + notification.getId());
        System.out.println("Authority: " + notification.getAuthorityDescription());
        System.out.println("Date: " + notification.getDate());
        System.out.println("Reference: " + notification.getReference());
        System.out.println("Status: " + notification.getStatus());
        System.out.println("Remark: " + notification.getRemark());

        Report report = reportRepository.findById(reportId);
        notification.setReport(report);

        if (notification.getId() == null) {
            authorityNotificationRepository.save(notification);
        } else {
            authorityNotificationRepository.update(notification);
        }

        return "redirect:/reports/edit/" + reportId;
    }

    // SHOW NOTIFICATIONS FOR A REPORT
    @GetMapping("/show/{reportId}")
    public String showAuthorityNotifications(@PathVariable Long reportId,
                                             org.springframework.ui.Model model) {

        model.addAttribute("authorityNotifications",
                authorityNotificationRepository.findByReportId(reportId));

        return "authority-notifications";
    }
}