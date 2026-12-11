package com.airesume.ats.workflow;

import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

@Component
public class AssessmentGate {
    private final JdbcTemplate jdbc;

    public AssessmentGate(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public void requirePassed(UUID application) {
        String blocker = jdbc.queryForObject("""
                SELECT CASE
                  WHEN EXISTS (SELECT 1 FROM latest_assessment_attempts s
                    WHERE s.application_id = a.id AND s.outcome IS DISTINCT FROM 'PASSED') THEN 'NOT_PASSED'
                  WHEN j.assessment_required AND NOT a.legacy_assessment_waiver AND NOT EXISTS
                    (SELECT 1 FROM latest_assessment_attempts s WHERE s.application_id = a.id) THEN 'NOT_ASSIGNED'
                END
                FROM applications a JOIN jobs j ON j.id = a.job_id WHERE a.id = ?
                """, String.class, application);
        if ("NOT_ASSIGNED".equals(blocker)) throw new ResponseStatusException(HttpStatus.CONFLICT,
                "This job requires an assessment. Assign it and record a passing result before proceeding to interview.");
        if ("NOT_PASSED".equals(blocker)) throw new ResponseStatusException(HttpStatus.CONFLICT,
                "Record a passing outcome for each assigned assessment before proceeding to interview.");
    }
}
