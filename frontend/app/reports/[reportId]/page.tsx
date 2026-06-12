import Link from "next/link";
import { notFound } from "next/navigation";
import { AppShell, PageHeader } from "@/components/layout";
import { getCreditReportDetail } from "@/lib/api";
import { routes } from "@/lib/routes/routes";
import { ReportDetailSummary } from "@/features/reports";
import styles from "./ReportDetailPage.module.css";

type ReportDetailPageProps = {
  params: Promise<{
    reportId: string;
  }>;
};

export default async function ReportDetailPage({ params }: ReportDetailPageProps) {
  const { reportId } = await params;
  const report = getCreditReportDetail(reportId);

  if (!report) {
    notFound();
  }

  return (
    <AppShell>
      <PageHeader
        actions={
          <Link className={styles.backLink} href={routes.reports}>
            목록으로 돌아가기
          </Link>
        }
        description={`${report.reportId} · ${report.issuerName}`}
        title={report.title}
      />
      <ReportDetailSummary report={report} />
    </AppShell>
  );
}
