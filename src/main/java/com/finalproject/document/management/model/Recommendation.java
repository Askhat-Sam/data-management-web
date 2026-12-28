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
@Table(name = "recommendations")
public class Recommendation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "responsible_department")
    private String responsibleDepartment;

    @Column(name = "responsible_staff")
    private String responsibleStaff;

    @Column(name = "recommendation_number")
    private String recommendationNumber;

    @Column(name = "recommendation_description")
    private String recommendationDescription;

    @Column(name = "recommendation_status")
    private String status;

    @Column(name = "recommendation_closure_date")
    private Date closureDate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "investigation_id", nullable = false)
    @ToString.Exclude
    private Investigation investigation;

    @Column(name = "recommendation_closure_remark")
    private String closureRemark;
}