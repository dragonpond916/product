"use client";

import { keepPreviousData, useQuery } from "@tanstack/react-query";
import { fetchCreditReportDetail, fetchCreditReports } from "@/lib/api";
import { reportQueryKeys } from "@/lib/query/queryKeys";
import type { ReportSearchCondition } from "@/types/report";

export function useReportsQuery(condition: ReportSearchCondition) {
  return useQuery({
    gcTime: 5 * 60_000,
    placeholderData: keepPreviousData,
    queryFn: () => fetchCreditReports(condition),
    queryKey: reportQueryKeys.list(condition),
    staleTime: 30_000,
  });
}

export function useReportDetailQuery(reportId: string) {
  return useQuery({
    gcTime: 5 * 60_000,
    queryFn: () => fetchCreditReportDetail(reportId),
    queryKey: reportQueryKeys.detail(reportId),
    staleTime: 30_000,
  });
}
