import { AppShell, PageHeader } from "@/components/layout";
import { Pagination } from "@/components/ui";
import { ReportHistoryTable } from "@/features/histories";
import {
  createHistoryListHref,
  parseHistorySearchParams,
} from "@/features/histories/historySearchParams";
import { searchReportViewHistories } from "@/lib/api";
import styles from "./HistoriesPage.module.css";

type HistoriesPageProps = {
  searchParams: Promise<Record<string, string | string[] | undefined>>;
};

export default async function HistoriesPage({ searchParams }: HistoriesPageProps) {
  const condition = parseHistorySearchParams(await searchParams);
  const historiesPage = searchReportViewHistories(condition);

  return (
    <AppShell>
      <PageHeader
        description="리포트 상세 조회 시각을 최신순으로 확인합니다."
        title="조회 이력"
      />
      <section className={styles.section} aria-label="조회 이력 목록">
        <div className={styles.summary}>
          총 <strong>{historiesPage.totalElements.toLocaleString()}</strong>건
        </div>
        <ReportHistoryTable histories={historiesPage.content} />
        <Pagination
          currentPage={historiesPage.page}
          getPageHref={(page) => createHistoryListHref(condition, { page })}
          totalPages={historiesPage.totalPages}
        />
      </section>
    </AppShell>
  );
}
