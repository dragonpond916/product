CREATE TABLE credit_reports (
    id VARCHAR(30) PRIMARY KEY,
    title VARCHAR(200) NOT NULL,
    credit_grade TINYINT NOT NULL,
    credit_score INT NOT NULL,
    total_debt_amount BIGINT NOT NULL,
    credit_card_limit_usage_rate DECIMAL(5, 2) NOT NULL,
    recent_delinquency_count INT NOT NULL,
    issuer_name VARCHAR(100) NOT NULL,
    issued_at DATE NOT NULL,
    personal_identifier VARCHAR(20) NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT ck_credit_reports_grade CHECK (credit_grade BETWEEN 1 AND 10),
    CONSTRAINT ck_credit_reports_score CHECK (credit_score BETWEEN 0 AND 1000),
    CONSTRAINT ck_credit_reports_total_debt CHECK (total_debt_amount >= 0),
    CONSTRAINT ck_credit_reports_card_usage CHECK (credit_card_limit_usage_rate BETWEEN 0 AND 100),
    CONSTRAINT ck_credit_reports_delinquency CHECK (recent_delinquency_count >= 0)
);

CREATE INDEX idx_credit_reports_title ON credit_reports (title);
CREATE INDEX idx_credit_reports_issuer_name ON credit_reports (issuer_name);
CREATE INDEX idx_credit_reports_credit_grade ON credit_reports (credit_grade);
CREATE INDEX idx_credit_reports_issued_at ON credit_reports (issued_at);
CREATE INDEX idx_credit_reports_credit_score ON credit_reports (credit_score);
