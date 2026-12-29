package com.finalproject.document.management.model;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "reports")
public class Report {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "report_id")
    private String reportId;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    @Column(name = "report_date")
    private LocalDate reportDate;

    @Column(name = "subject")
    private String subject;

    @Column(name = "aircraft_registration")
    private String aircraftRegistration;

    @Column(name = "risk_level")
    private Long riskLevel;

    @OneToMany(mappedBy = "report", fetch = FetchType.LAZY)
    @ToString.Exclude
    private List<AuthorityNotification> authorityNotifications = new ArrayList<>();

    @Column(name = "investigation_id")
    private Long investigationId;

    @Column(name = "report_text")
    private String reportText;

    @Column(name="responsible")
    private String responsible;

    @Column(name = "airport_of_occurrence")
    private String airportOfOccurrence;

    private String comment;
    private String feedback;

    @Column(name = "risk_root_cause")
    private String riskRootCause;

    @Column(name = "risk_root_cause_group")
    private String riskRootCauseGroup;

    @Enumerated(EnumType.STRING)
    @Column(name = "report_status")
    private ReportStatus reportStatus;
    @Enumerated(EnumType.STRING)
    @Column(name = "kind_of_report")
    private ReportType kindOfReport;

    @Column(name = "event_group")
    private String eventGroup;

    @Column(name = "event_type")
    private String eventType;

    @Enumerated(EnumType.STRING)
    @Column(name = "sag_status")
    private SagStatus sagStatus;

    @Column(name = "root_cause")
    private String rootCause;

    @Column(name = "corrective_actions")
    private String correctiveActions;

    @Column(name = "preventive_actions")
    private String preventiveActions;

    @Transient
    private String authorityNames;

    @OneToMany(mappedBy = "report", fetch = FetchType.LAZY)
    @ToString.Exclude
    private List<SagMeetingReview> sagMeetingReviews = new ArrayList<>();

    @OneToMany(
            mappedBy = "report",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<Indicator> spiList = new ArrayList<>();

}
