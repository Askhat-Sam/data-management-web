package com.finalproject.document.management.model;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.sql.Date;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "investigations")
public class Investigation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Enumerated(EnumType.STRING)
    @Column(name = "investigation_stage")
    private InvestigationStage investigationStage;
    @Column(name = "responsible")
    private String responsible;
    @Column(name = "closure_date")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate closureDate;
    // Associated Report object (Populated via SQL JOIN)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "report_id", nullable = false)
    @ToString.Exclude
    private Report report;
    @OneToMany(mappedBy = "investigation", cascade = CascadeType.ALL, orphanRemoval = true)
    @ToString.Exclude
    private List<Recommendation> recommendationList = new ArrayList<>();
}
