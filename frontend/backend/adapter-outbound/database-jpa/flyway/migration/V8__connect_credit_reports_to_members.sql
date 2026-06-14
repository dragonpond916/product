ALTER TABLE credit_reports ADD COLUMN member_id BIGINT;

UPDATE credit_reports
SET member_id = CASE
    WHEN MOD(CAST(SUBSTRING(id, 4) AS INT), 2) = 0 THEN 2
    ELSE 1
END;

ALTER TABLE credit_reports ALTER COLUMN member_id SET NOT NULL;

ALTER TABLE credit_reports
    ADD CONSTRAINT fk_credit_reports_member
    FOREIGN KEY (member_id) REFERENCES members (id);

CREATE INDEX idx_credit_reports_member_id ON credit_reports (member_id);
CREATE INDEX idx_credit_reports_member_issued_at ON credit_reports (member_id, issued_at);
CREATE INDEX idx_credit_reports_member_credit_score ON credit_reports (member_id, credit_score);
