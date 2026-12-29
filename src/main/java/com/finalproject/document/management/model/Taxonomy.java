package com.finalproject.document.management.model;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.*;
import lombok.*;

import java.util.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "taxonomies")
public class Taxonomy {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String type;

    private String description;

    private String location;

    @Column(name = "document_reference")
    private String documentReference;


    // Linked taxonomy IDs: Threats
    @ElementCollection
    @CollectionTable(
            name = "taxonomy_threats",
            joinColumns = @JoinColumn(name = "taxonomy_id")
    )
    @Column(name = "linked_taxonomy_id")
    private List<Long> threats = new ArrayList<>();


    // Linked taxonomy IDs: Controls
    @ElementCollection
    @CollectionTable(
            name = "taxonomy_controls",
            joinColumns = @JoinColumn(name = "taxonomy_id")
    )
    @Column(name = "linked_taxonomy_id")
    private List<Long> controls = new ArrayList<>();


    // Linked taxonomy IDs: Consequences
    @ElementCollection
    @CollectionTable(
            name = "taxonomy_consequences",
            joinColumns = @JoinColumn(name = "taxonomy_id")
    )
    @Column(name = "linked_taxonomy_id")
    private List<Long> consequences = new ArrayList<>();


    // Frequency map stored as JSON
    @Convert(converter = FrequencyMapConverter.class)
    @Column(name = "frequency_map", columnDefinition = "TEXT")
    private Map<Integer, Map<String, Set<String>>> frequencyMap = new HashMap<>();


}