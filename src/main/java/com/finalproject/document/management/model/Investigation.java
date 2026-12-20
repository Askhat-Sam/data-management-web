package com.finalproject.document.management.model;

import jakarta.persistence.*;
import lombok.*;

import java.sql.Date;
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
    @Column(name = "investigation_stage")
    private String investigationStage;
    @Column(name = "responsible")
    private String responsible;
    @Column(name = "closure_date")
    private Date closureDate;
    // Associated Report object (Populated via SQL JOIN)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "report_id", nullable = false)
    @ToString.Exclude
    private Report report;
}
