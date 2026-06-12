import type { HistorySearchCondition } from "@/types/report";

type SearchParams = Record<string, string | string[] | undefined>;

export function parseHistorySearchParams(params: SearchParams): HistorySearchCondition {
  return {
    page: parsePositiveNumber(getFirstValue(params.page), 1),
    size: parsePositiveNumber(getFirstValue(params.size), 10),
  };
}

export function createHistoryListHref(
  condition: HistorySearchCondition,
  overrides: Partial<HistorySearchCondition>,
) {
  const nextCondition = {
    ...condition,
    ...overrides,
  };
  const query = new URLSearchParams();

  query.set("page", String(nextCondition.page));
  query.set("size", String(nextCondition.size));

  return `/mypage/histories?${query.toString()}`;
}

function getFirstValue(value: string | string[] | undefined) {
  if (Array.isArray(value)) {
    return value[0] ?? "";
  }

  return value ?? "";
}

function parsePositiveNumber(value: string, fallback: number) {
  const number = Number(value);

  if (Number.isInteger(number) && number > 0) {
    return number;
  }

  return fallback;
}
