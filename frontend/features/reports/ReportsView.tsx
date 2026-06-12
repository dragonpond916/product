"use client";

import { Suspense } from "react";
import { AppShell, PageHeader } from "@/components/layout";
import { EmptyState, ErrorState, LoadingState, Pagination } from "@/components/ui";
import type { ReportSearchCondition } from "@/types/report";
import { createReportListHref } from "./reportSearchParams";
import { ReportSearchForm } from "./ReportSearchForm";
import { ReportSortSelect } from "./ReportSortSelect";
import { ReportTable } from "./ReportTable";
import { useReportsQuery } from "./useReportQueries";
import styles from "./ReportsView.module.css";

type ReportsViewProps = {
  condition: ReportSearchCondition;
};

export function ReportsView({ condition }: ReportsViewProps) {
  const reportsQuery = useReportsQuery(condition);
  const reportsPage = reportsQuery.data;

  return (
    <AppShell>
      <PageHeader
        description="신용등급, 발급일, 발급기관 조건으로 신용평가정보 리포트를 조회합니다."
        title="신용평가정보 리포트"
      />

      <div className={styles.pageContent}>
        <ReportSearchForm condition={condition} />

        <section className={styles.resultSection} aria-label="리포트 목록">
          <div className={styles.resultToolbar}>
            <span className={styles.resultCount}>
              총 <strong>{(reportsPage?.totalElements ?? 0).toLocaleString()}</strong>건
            </span>
            <div className={styles.sortControl}>
              <Suspense fallback={null}>
                <ReportSortSelect value={condition.sort} />
              </Suspense>
            </div>
          </div>

          {reportsQuery.isLoading ? (
            <LoadingState description="Mock API 응답을 기다리는 중입니다." title="리포트 조회 중" />
          ) : null}

          {reportsQuery.isError ? (
            <ErrorState description="잠시 후 다시 조회해 주세요." title="리포트 조회 실패" />
          ) : null}

          {reportsPage && reportsPage.totalElements === 0 ? (
            <EmptyState description="검색 조건을 변경해 다시 조회해 주세요." title="검색 결과 없음" />
          ) : null}

          {reportsPage && reportsPage.totalElements > 0 ? (
            <>
              <ReportTable reports={reportsPage.content} />
              <Pagination
                currentPage={reportsPage.page}
                getPageHref={(page) => createReportListHref(condition, { page })}
                totalPages={reportsPage.totalPages}
              />
            </>
          ) : null}
        </section>
      </div>
    </AppShell>
  );
}
