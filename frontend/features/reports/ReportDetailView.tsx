"use client";

import { useEffect } from "react";
import { useQueryClient } from "@tanstack/react-query";
import Link from "next/link";
import { AppShell, PageHeader } from "@/components/layout";
import { EmptyState, ErrorState, LoadingState } from "@/components/ui";
import { historyQueryKeys } from "@/lib/query/queryKeys";
import { routes } from "@/lib/routes/routes";
import { ReportDetailSummary } from "./ReportDetailSummary";
import { useReportDetailQuery } from "./useReportQueries";
import styles from "./ReportDetailView.module.css";

type ReportDetailViewProps = {
  reportId: string;
};

export function ReportDetailView({ reportId }: ReportDetailViewProps) {
  const queryClient = useQueryClient();
  const reportQuery = useReportDetailQuery(reportId);
  const report = reportQuery.data;

  useEffect(() => {
    if (report) {
      queryClient.invalidateQueries({ queryKey: historyQueryKeys.all });
    }
  }, [queryClient, report]);

  if (reportQuery.isLoading) {
    return (
      <AppShell>
        <PageHeader description={reportId} title="리포트 상세" />
        <LoadingState description="Mock API 응답을 기다리는 중입니다." title="상세 조회 중" />
      </AppShell>
    );
  }

  if (reportQuery.isError) {
    return (
      <AppShell>
        <PageHeader description={reportId} title="리포트 상세" />
        <ErrorState description="잠시 후 다시 조회해 주세요." title="상세 조회 실패" />
      </AppShell>
    );
  }

  if (!report) {
    return (
      <AppShell>
        <PageHeader description={reportId} title="리포트 상세" />
        <EmptyState description="요청한 리포트 ID를 확인해 주세요." title="리포트를 찾을 수 없음" />
      </AppShell>
    );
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
