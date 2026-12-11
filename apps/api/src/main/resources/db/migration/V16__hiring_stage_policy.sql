ALTER TABLE jobs ADD COLUMN assessment_required BOOLEAN NOT NULL DEFAULT TRUE;
ALTER TABLE applications ADD COLUMN legacy_assessment_waiver BOOLEAN NOT NULL DEFAULT FALSE;

-- Preserve interview commitments already in flight before introducing the default gate.
UPDATE applications a SET legacy_assessment_waiver = TRUE
WHERE a.status IN ('IN_REVIEW', 'INTERVIEW', 'OFFER')
  AND NOT EXISTS (SELECT 1 FROM assessment_assignments s WHERE s.application_id = a.id)
  AND (
    a.status IN ('INTERVIEW', 'OFFER')
    OR EXISTS (SELECT 1 FROM interview_offers o
               WHERE o.application_id = a.id AND o.closed_at IS NULL)
    OR EXISTS (SELECT 1 FROM application_interviews i
               WHERE i.application_id = a.id AND i.cancelled_at IS NULL)
  );
