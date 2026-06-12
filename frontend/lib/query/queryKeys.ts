import type { HistorySearchCondition, ReportSearchCondition } from "@/types/report";

export const reportQueryKeys = {
  all: ["reports"] as const,
  list: (condition: ReportSearchCondition) => ["reports", condition] as const,
  detail: (reportId: string) => ["report", reportId] as const,
};

export const historyQueryKeys = {
  all: ["my-report-view-histories"] as const,
  list: (condition: HistorySearchCondition) =>
    ["my-report-view-histories", condition] as const,
};
