"use client";

import { AppShell, PageHeader } from "@/components/layout";
import { EmptyState, ErrorState, LoadingState, Pagination } from "@/components/ui";
import type { HistorySearchCondition } from "@/types/report";
import { createHistoryListHref } from "./historySearchParams";
import { ReportHistoryTable } from "./ReportHistoryTable";
import { useReportHistoriesQuery } from "./useHistoryQueries";
import styles from "./HistoriesView.module.css";

type HistoriesViewProps = {
  condition: HistorySearchCondition;
};

export function HistoriesView({ condition }: HistoriesViewProps) {
  const historiesQuery = useReportHistoriesQuery(condition);
  const historiesPage = historiesQuery.data;

  return (
    <AppShell>
      <PageHeader
        description="리포트 상세 조회 시각을 최신순으로 확인합니다."
        title="조회 이력"
      />
      <section className={styles.section} aria-label="조회 이력 목록">
        <div className={styles.summary}>
          총 <strong>{(historiesPage?.totalElements ?? 0).toLocaleString()}</strong>건
        </div>

        {historiesQuery.isLoading ? (
          <LoadingState description="Mock API 응답을 기다리는 중입니다." title="조회 이력 조회 중" />
        ) : null}

        {historiesQuery.isError ? (
          <ErrorState description="잠시 후 다시 조회해 주세요." title="조회 이력 조회 실패" />
        ) : null}

        {historiesPage && historiesPage.totalElements === 0 ? (
          <EmptyState description="리포트 상세 페이지를 조회하면 이력이 기록됩니다." title="조회 이력 없음" />
        ) : null}

        {historiesPage && historiesPage.totalElements > 0 ? (
          <>
            <ReportHistoryTable histories={historiesPage.content} />
            <Pagination
              currentPage={historiesPage.page}
              getPageHref={(page) => createHistoryListHref(condition, { page })}
              totalPages={historiesPage.totalPages}
            />
          </>
        ) : null}
      </section>
    </AppShell>
  );
}
