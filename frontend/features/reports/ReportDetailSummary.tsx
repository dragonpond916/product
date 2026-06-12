import type { CreditReportDetail } from "@/types/report";
import { CreditGradeBadge } from "./CreditGradeBadge";
import { CreditMetricPanel } from "./CreditMetricPanel";
import { CreditScoreGraph } from "./CreditScoreGraph";
import { MaskedPersonalInfo } from "./MaskedPersonalInfo";
import styles from "./ReportDetailSummary.module.css";

type ReportDetailSummaryProps = {
  report: CreditReportDetail;
};

export function ReportDetailSummary({ report }: ReportDetailSummaryProps) {
  return (
    <div className={styles.detail}>
      <section className={styles.scoreSection} aria-labelledby="score-title">
        <div className={styles.scoreText}>
          <h2 id="score-title">신용점수</h2>
          <p>{report.scoreDescription}</p>
        </div>
        <CreditScoreGraph score={report.creditScore} />
      </section>

      <section className={styles.summaryGrid} aria-label="리포트 상세 정보">
        <DetailItem label="신용등급" value={<CreditGradeBadge grade={report.creditGrade} />} />
        <DetailItem label="발급기관" value={report.issuerName} />
        <DetailItem label="발급일자" value={report.issuedAt} />
        <DetailItem label="위험구분" value={report.riskComment} />
      </section>

      <CreditMetricPanel
        cardLimitUsageRate={report.creditCardLimitUsageRate}
        recentDelinquencyCount={report.recentDelinquencyCount}
        totalDebtAmount={report.totalDebtAmount}
      />

      <MaskedPersonalInfo value={report.maskedPersonalIdentifier} />
    </div>
  );
}

function DetailItem({ label, value }: { label: string; value: React.ReactNode }) {
  return (
    <div className={styles.detailItem}>
      <span>{label}</span>
      <strong>{value}</strong>
    </div>
  );
}
