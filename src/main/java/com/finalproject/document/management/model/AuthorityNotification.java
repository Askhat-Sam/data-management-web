package com.finalproject.document.management.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

import java.sql.Date;
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "authority_notification")
public class AuthorityNotification {
    @Id
    private Long id;
    @Column(name = "authority_description")
    private String authorityDescription;
    @Column(name = "date")
    private Date date;
    @Column(name = "remark")
    private String remark;
    @Column(name = "status")
    private String status;
}
