import Link from "next/link";
import { Table, type TableColumn } from "@/components/ui";
import { routes } from "@/lib/routes/routes";
import type { ReportViewHistory } from "@/types/report";
import { CreditGradeBadge } from "@/features/reports";
import styles from "./ReportHistoryTable.module.css";

type ReportHistoryTableProps = {
  histories: ReportViewHistory[];
};

export function ReportHistoryTable({ histories }: ReportHistoryTableProps) {
  const columns: TableColumn<ReportViewHistory>[] = [
    {
      header: "조회일시",
      key: "viewedAt",
      render: (history) => <span className={styles.viewedAt}>{history.viewedAt}</span>,
      width: "160px",
    },
    {
      header: "리포트 아이디",
      key: "reportId",
      render: (history) => history.reportId,
      width: "140px",
    },
    {
      header: "리포트 제목",
      key: "title",
      render: (history) => (
        <Link className={styles.titleLink} href={routes.reportDetail(history.reportId)}>
          {history.title}
        </Link>
      ),
    },
    {
      align: "center",
      header: "신용등급",
      key: "creditGrade",
      render: (history) => <CreditGradeBadge grade={history.creditGrade} />,
      width: "110px",
    },
    {
      align: "right",
      header: "신용점수",
      key: "creditScore",
      render: (history) => history.creditScore.toLocaleString(),
      width: "110px",
    },
    {
      header: "발급기관명",
      key: "issuerName",
      render: (history) => history.issuerName,
      width: "150px",
    },
    {
      header: "발급일",
      key: "issuedAt",
      render: (history) => history.issuedAt,
      width: "130px",
    },
  ];

  return (
    <Table
      columns={columns}
      emptyMessage="조회 이력이 없습니다."
      rowKey={(history) => history.historyId}
      rows={histories}
    />
  );
}
