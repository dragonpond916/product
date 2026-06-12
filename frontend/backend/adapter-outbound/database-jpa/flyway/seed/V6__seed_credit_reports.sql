INSERT INTO credit_reports (
    id,
    title,
    credit_grade,
    credit_score,
    total_debt_amount,
    credit_card_limit_usage_rate,
    recent_delinquency_count,
    issuer_name,
    issued_at,
    personal_identifier,
    created_at,
    updated_at
)
SELECT
    CONCAT('CR-', LPAD(CAST(seq AS VARCHAR), 5, '0')),
    CONCAT(report_title, CONCAT(' ', LPAD(CAST(seq AS VARCHAR), 2, '0'))),
    grade,
    GREATEST(960 - ((grade - 1) * 58) - MOD(seq * 11, 37), 120),
    (grade * 4800000) + (MOD(seq, 9) * 1350000),
    LEAST(12 + (grade * 6) + MOD(seq * 5, 18), 96),
    CASE
        WHEN grade <= 3 THEN CASE WHEN MOD(seq, 11) = 0 THEN 1 ELSE 0 END
        WHEN grade <= 7 THEN CASE WHEN MOD(seq, 5) = 0 THEN 2 WHEN MOD(seq, 3) = 0 THEN 1 ELSE 0 END
        ELSE CASE WHEN MOD(seq, 2) = 0 THEN 3 ELSE 2 END
    END,
    issuer_name,
    DATEADD('DAY', seq * 5, DATE '2026-01-01'),
    CONCAT('900101-', CONCAT(CAST(MOD(seq, 4) + 1 AS VARCHAR), LPAD(CAST(seq AS VARCHAR), 6, '0'))),
    CURRENT_TIMESTAMP,
    CURRENT_TIMESTAMP
FROM (
    SELECT
        "X" AS seq,
        CAST(MOD("X" - 1, 10) + 1 AS INT) AS grade,
        CASE MOD("X" - 1, 5)
            WHEN 0 THEN '정기 신용평가 리포트'
            WHEN 1 THEN '개인 신용 종합 분석'
            WHEN 2 THEN '금융 거래 안정성 진단'
            WHEN 3 THEN '상환 이력 기반 신용 리포트'
            ELSE '신용 점수 변동 분석'
        END AS report_title,
        CASE MOD("X" - 1, 5)
            WHEN 0 THEN '서울신용평가'
            WHEN 1 THEN '한국크레딧데이터'
            WHEN 2 THEN '대한금융인증'
            WHEN 3 THEN '한빛신용정보'
            ELSE '미래평가센터'
        END AS issuer_name
    FROM SYSTEM_RANGE(1, 60)
) report_seed;
