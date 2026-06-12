CREATE TABLE report_view_histories (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    member_id BIGINT NOT NULL,
    report_id VARCHAR(30) NOT NULL,
    viewed_at TIMESTAMP NOT NULL,
    CONSTRAINT fk_report_view_histories_member FOREIGN KEY (member_id) REFERENCES members (id),
    CONSTRAINT fk_report_view_histories_report FOREIGN KEY (report_id) REFERENCES credit_reports (id)
);

CREATE INDEX idx_report_view_histories_member_viewed ON report_view_histories (member_id, viewed_at);
CREATE INDEX idx_report_view_histories_report_id ON report_view_histories (report_id);
