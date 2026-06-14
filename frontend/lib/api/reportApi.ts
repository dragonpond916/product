import type { PageResponse } from "@/types/pagination";
import type {
  CreditReportDetail,
  CreditReportSummary,
  HistorySearchCondition,
  ReportSearchCondition,
  ReportViewHistory,
} from "@/types/report";
import { httpClient } from "./httpClient";

export async function fetchCreditReports(condition: ReportSearchCondition) {
  const response = await httpClient.get<PageResponse<CreditReportSummary>>("/reports", {
    params: toReportSearchParams(condition),
  });

  return response.data;
}

export async function fetchCreditReportDetail(reportId: string) {
  const response = await httpClient.get<CreditReportDetail>(`/reports/${reportId}`);

  return response.data;
}

export async function fetchReportViewHistories(condition: HistorySearchCondition) {
  const response = await httpClient.get<PageResponse<ReportViewHistory>>(
    "/me/report-view-histories",
    {
      params: condition,
    },
  );

  return {
    ...response.data,
    content: response.data.content.map(toReportViewHistory),
  };
}

function toReportSearchParams(condition: ReportSearchCondition) {
  return {
    grade: condition.grade === "" ? undefined : condition.grade,
    issuedFrom: condition.issuedFrom || undefined,
    issuedTo: condition.issuedTo || undefined,
    keyword: condition.keyword || undefined,
    page: condition.page,
    size: condition.size,
    sort: condition.sort,
  };
}

function toReportViewHistory(history: ReportViewHistory): ReportViewHistory {
  return {
    ...history,
    viewedAt: history.viewedAt.replace("T", " ").slice(0, 16),
  };
}
