import { Suspense } from "react";
import { AppShell, PageHeader } from "@/components/layout";
import { Pagination } from "@/components/ui";
import { searchCreditReports } from "@/lib/api";
import {
  createReportListHref,
  parseReportSearchParams,
  ReportSearchForm,
  ReportSortSelect,
  ReportTable,
} from "@/features/reports";
import styles from "./ReportsPage.module.css";

type ReportsPageProps = {
  searchParams: Promise<Record<string, string | string[] | undefined>>;
};

export default async function ReportsPage({ searchParams }: ReportsPageProps) {
  const condition = parseReportSearchParams(await searchParams);
  const reportsPage = searchCreditReports(condition);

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
              총 <strong>{reportsPage.totalElements.toLocaleString()}</strong>건
            </span>
            <div className={styles.sortControl}>
              <Suspense fallback={null}>
                <ReportSortSelect value={condition.sort} />
              </Suspense>
            </div>
          </div>

          <ReportTable reports={reportsPage.content} />

          <Pagination
            currentPage={reportsPage.page}
            getPageHref={(page) => createReportListHref(condition, { page })}
            totalPages={reportsPage.totalPages}
          />
        </section>
      </div>
    </AppShell>
  );
}
