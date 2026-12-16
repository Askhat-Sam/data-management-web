package com.finalproject.document.management.controller;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class HomeController {

    private final JdbcTemplate jdbcTemplate;

    public HomeController(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @GetMapping({"/", "/test"})
    public String getHomePage(Model model) {

        var notes = jdbcTemplate.queryForList(
                "SELECT * FROM dashboard_notes ORDER BY created_at DESC"
        );

        model.addAttribute("notes", notes);

        return "index";
    }

    @PostMapping("/save-note")
    public String saveNote(
            @RequestParam("note") String note,
            RedirectAttributes redirectAttributes) {

        jdbcTemplate.update(
                "INSERT INTO dashboard_notes (note) VALUES (?)",
                note
        );

        redirectAttributes.addFlashAttribute(
                "message", "Note saved successfully!"
        );

        return "redirect:/";
    }
}