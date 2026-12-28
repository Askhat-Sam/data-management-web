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
@Table(name = "indicators")
public class Indicator {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "report_id", nullable = false)
    private Report report;

    @Column(name = "indicator_name")
    private String indicatorName;

    @Column(name = "indicator_group")
    private String indicatorGroup;

    @Column(name = "indicator_status")
    private String indicatorStatus;
    @Column(name = "indicator_comment")
    private String indicatorComment;
}
