package com.finalproject.document.management.controller;

import com.finalproject.document.management.repository.interfaces.InvestigationRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("investigations")
public class InvestigationController {
    private final InvestigationRepository investigationRepository;

    public InvestigationController(InvestigationRepository investigationRepository) {
        this.investigationRepository = investigationRepository;
    }

    @GetMapping
    public String showInvestigations(Model model) {
        model.addAttribute("investigations", investigationRepository.findAll());
        return "investigations";
    }
}
