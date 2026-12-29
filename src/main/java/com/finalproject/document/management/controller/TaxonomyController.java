package com.finalproject.document.management.controller;

import com.finalproject.document.management.model.Taxonomy;
import com.finalproject.document.management.repository.interfaces.TaxonomyRepository;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/taxonomies")
public class TaxonomyController {

    private final TaxonomyRepository taxonomyRepository;

    public TaxonomyController(TaxonomyRepository taxonomyRepository) {
        this.taxonomyRepository = taxonomyRepository;
    }

    // Display taxonomy list
    @GetMapping({"", "/"})
    public String showTaxonomies(Model model) {

        List<Taxonomy> taxonomies = taxonomyRepository.findAll();

        model.addAttribute("taxonomies", taxonomies);

        return "taxonomies";
    }

    // Open new taxonomy form
    @GetMapping("/new")
    public String newTaxonomy(Model model) {

        model.addAttribute("taxonomy", new Taxonomy());

        return "taxonomy-edit";
    }

    // Save new taxonomy
    @PostMapping("/save")
    public String saveTaxonomy(
            @ModelAttribute("taxonomy") Taxonomy taxonomy) {

        taxonomyRepository.save(taxonomy);

        return "redirect:/taxonomies";
    }
}