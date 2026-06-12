import Link from "next/link";
import { Table, type TableColumn } from "@/components/ui";
import { routes } from "@/lib/routes/routes";
import type { CreditReportSummary } from "@/types/report";
import { CreditGradeBadge } from "./CreditGradeBadge";
import styles from "./ReportTable.module.css";

type ReportTableProps = {
  reports: CreditReportSummary[];
};

export function ReportTable({ reports }: ReportTableProps) {
  const columns: TableColumn<CreditReportSummary>[] = [
    {
      header: "리포트 아이디",
      key: "reportId",
      render: (report) => <span className={styles.reportId}>{report.reportId}</span>,
      width: "140px",
    },
    {
      header: "리포트 제목",
      key: "title",
      render: (report) => (
        <Link className={styles.titleLink} href={routes.reportDetail(report.reportId)}>
          {report.title}
        </Link>
      ),
    },
    {
      align: "center",
      header: "신용등급",
      key: "creditGrade",
      render: (report) => <CreditGradeBadge grade={report.creditGrade} />,
      width: "110px",
    },
    {
      align: "right",
      header: "신용점수",
      key: "creditScore",
      render: (report) => report.creditScore.toLocaleString(),
      width: "110px",
    },
    {
      header: "발급기관명",
      key: "issuerName",
      render: (report) => report.issuerName,
      width: "150px",
    },
    {
      header: "발급일",
      key: "issuedAt",
      render: (report) => report.issuedAt,
      width: "130px",
    },
  ];

  return (
    <Table
      columns={columns}
      emptyMessage="조건에 맞는 리포트가 없습니다."
      rowKey={(report) => report.reportId}
      rows={reports}
    />
  );
}
