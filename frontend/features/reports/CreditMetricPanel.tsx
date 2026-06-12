import styles from "./CreditMetricPanel.module.css";

type CreditMetricPanelProps = {
  cardLimitUsageRate: number;
  recentDelinquencyCount: number;
  totalDebtAmount: number;
};

export function CreditMetricPanel({
  cardLimitUsageRate,
  recentDelinquencyCount,
  totalDebtAmount,
}: CreditMetricPanelProps) {
  return (
    <section className={styles.panel} aria-label="추가 신용지표">
      <MetricItem
        description="현재 보유한 대출성 채무 합계"
        label="총 대출 잔액"
        value={`${formatCurrency(totalDebtAmount)}원`}
      />
      <MetricItem
        description="카드 한도 대비 사용 비율"
        label="카드 한도 사용률"
        value={`${cardLimitUsageRate}%`}
      />
      <MetricItem
        description="최근 1년 기준 연체 발생 횟수"
        label="최근 1년 연체 건수"
        value={`${recentDelinquencyCount}건`}
      />
    </section>
  );
}

function MetricItem({
  description,
  label,
  value,
}: {
  description: string;
  label: string;
  value: string;
}) {
  return (
    <div className={styles.metric}>
      <span>{label}</span>
      <strong>{value}</strong>
      <p>{description}</p>
    </div>
  );
}

function formatCurrency(value: number) {
  return new Intl.NumberFormat("ko-KR").format(value);
}
