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
@Table(name = "sag_meeting_reviews")
public class SagMeetingReview {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "report_id", nullable = false)
    @ToString.Exclude
    private Report report;
    @Column(name = "sag_number")
    private Long sagNumber;
    @Column(name = "sag_date")
    private Date sagDate;
    @Column(name = "sag_status")
    private String sagStatus;
    @Column(name = "sag_review")
    private String sagReview;
}
