"use client";

import { keepPreviousData, useQuery } from "@tanstack/react-query";
import { fetchReportViewHistories } from "@/lib/api";
import { historyQueryKeys } from "@/lib/query/queryKeys";
import type { HistorySearchCondition } from "@/types/report";

export function useReportHistoriesQuery(condition: HistorySearchCondition) {
  return useQuery({
    gcTime: 5 * 60_000,
    placeholderData: keepPreviousData,
    queryFn: () => fetchReportViewHistories(condition),
    queryKey: historyQueryKeys.list(condition),
    staleTime: 10_000,
  });
}
