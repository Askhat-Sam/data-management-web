package com.finalproject.document.management.repository;

import com.finalproject.document.management.model.Report;

import com.finalproject.document.management.model.ReportStatus;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.Types;
import java.time.LocalDate;
import java.util.List;

@Repository
public class ReportRepository {

    private final JdbcTemplate jdbcTemplate;

    public ReportRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Transactional
    public void save(Report report) {

        String sql = """
            INSERT INTO reports (
                report_id,
                report_date,
                subject,
                aircraft_registration,
                risk_level,
                investigation_id,
                report_text,
                responsible,
                airport_of_occurrence,
                comment,
                feedback,
                risk_root_cause,
                risk_root_cause_group,
                report_status,
                kind_of_report,
                event_group,
                event_type
            )
            VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
            """;

        KeyHolder keyHolder = new GeneratedKeyHolder();

        // Insert report and retrieve generated ID
        jdbcTemplate.update(connection -> {

            PreparedStatement ps = connection.prepareStatement(
                    sql,
                    new String[]{"id"}
            );

            ps.setString(1, report.getReportId());

            if (report.getReportDate() != null) {
                ps.setObject(2, report.getReportDate());
            } else {
                ps.setNull(2, Types.DATE);
            }

            ps.setString(3, report.getSubject());
            ps.setString(4, report.getAircraftRegistration());

            ps.setObject(5, report.getRiskLevel(), Types.BIGINT);
            ps.setObject(6, report.getInvestigationId(), Types.BIGINT);

            ps.setString(7, report.getReportText());
            ps.setString(8, report.getResponsible());
            ps.setString(9, report.getAirportOfOccurrence());
            ps.setString(10, report.getComment());
            ps.setString(11, report.getFeedback());
            ps.setString(12, report.getRiskRootCause());
            ps.setString(13, report.getRiskRootCauseGroup());

            ps.setString(
                    14,
                    report.getReportStatus() != null
                            ? report.getReportStatus().name()
                            : null
            );

            ps.setString(15, report.getKindOfReport());
            ps.setString(16, report.getEventGroup());
            ps.setString(17, report.getEventType());

            return ps;

        }, keyHolder);

        // Retrieve generated report ID
        long generatedId = keyHolder.getKey().longValue();

        report.setId(generatedId);

        // Save authorities
        List<Long> authorities = report.getAuthorityInformedList();

        if (authorities != null && !authorities.isEmpty()) {

            String authoritySql = """
                INSERT INTO report_authorities (
                    report_id,
                    authority_id
                )
                VALUES (?, ?)
                ON CONFLICT (report_id, authority_id) DO NOTHING
                """;

            jdbcTemplate.batchUpdate(
                    authoritySql,
                    authorities,
                    authorities.size(),
                    (ps, authorityId) -> {
                        ps.setLong(1, generatedId);
                        ps.setLong(2, authorityId);
                    }
            );
        }
    }

    public List<Report> findAll() {
        String sql = "SELECT * FROM reports ORDER BY id DESC";

        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            Report report = new Report();

            report.setId(rs.getLong("id"));
            report.setReportId(rs.getString("report_id"));
            report.setReportDate(rs.getObject("report_date", LocalDate.class));
            report.setSubject(rs.getString("subject"));
            report.setAircraftRegistration(rs.getString("aircraft_registration"));
            report.setRiskLevel(rs.getObject("risk_level", Long.class));
            report.setInvestigationId(rs.getObject("investigation_id", Long.class));
            report.setReportText(rs.getString("report_text"));
            report.setResponsible(rs.getString("responsible"));
            report.setAirportOfOccurrence(rs.getString("airport_of_occurrence"));
            report.setComment(rs.getString("comment"));
            report.setFeedback(rs.getString("feedback"));
            report.setRiskRootCause(rs.getString("risk_root_cause"));
            report.setRiskRootCauseGroup(rs.getString("risk_root_cause_group"));

            String status = rs.getString("report_status");
            if (status != null) {
                report.setReportStatus(ReportStatus.valueOf(status));
            }

            report.setKindOfReport(rs.getString("kind_of_report"));
            report.setEventGroup(rs.getString("event_group"));
            report.setEventType(rs.getString("event_type"));

            return report;
        });
    }
}
