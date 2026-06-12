import type { CreditGrade, ReportSearchCondition, ReportSort } from "@/types/report";

type SearchParams = Record<string, string | string[] | undefined>;

const defaultCondition: ReportSearchCondition = {
  grade: "",
  issuedFrom: "",
  issuedTo: "",
  keyword: "",
  page: 1,
  size: 10,
  sort: "ISSUED_AT_DESC",
};

const allowedSorts: ReportSort[] = [
  "ISSUED_AT_ASC",
  "ISSUED_AT_DESC",
  "CREDIT_SCORE_ASC",
  "CREDIT_SCORE_DESC",
];

export function parseReportSearchParams(params: SearchParams): ReportSearchCondition {
  const sort = parseSort(getFirstValue(params.sort));

  return {
    grade: parseGrade(getFirstValue(params.grade)),
    issuedFrom: getFirstValue(params.issuedFrom),
    issuedTo: getFirstValue(params.issuedTo),
    keyword: getFirstValue(params.keyword),
    page: parsePositiveNumber(getFirstValue(params.page), defaultCondition.page),
    size: parsePositiveNumber(getFirstValue(params.size), defaultCondition.size),
    sort,
  };
}

export function createReportListHref(
  condition: ReportSearchCondition,
  overrides: Partial<ReportSearchCondition>,
) {
  const nextCondition = {
    ...condition,
    ...overrides,
  };
  const query = new URLSearchParams();

  appendIfPresent(query, "keyword", nextCondition.keyword);
  appendIfPresent(query, "grade", String(nextCondition.grade));
  appendIfPresent(query, "issuedFrom", nextCondition.issuedFrom);
  appendIfPresent(query, "issuedTo", nextCondition.issuedTo);
  appendIfPresent(query, "sort", nextCondition.sort);
  query.set("page", String(nextCondition.page));
  query.set("size", String(nextCondition.size));

  return `/reports?${query.toString()}`;
}

function getFirstValue(value: string | string[] | undefined) {
  if (Array.isArray(value)) {
    return value[0] ?? "";
  }

  return value ?? "";
}

function parseGrade(value: string): CreditGrade | "" {
  const grade = Number(value);

  if (Number.isInteger(grade) && grade >= 1 && grade <= 10) {
    return grade as CreditGrade;
  }

  return "";
}

function parseSort(value: string): ReportSort {
  if (allowedSorts.includes(value as ReportSort)) {
    return value as ReportSort;
  }

  return defaultCondition.sort;
}

function parsePositiveNumber(value: string, fallback: number) {
  const number = Number(value);

  if (Number.isInteger(number) && number > 0) {
    return number;
  }

  return fallback;
}

function appendIfPresent(query: URLSearchParams, key: string, value: string) {
  if (value.length > 0) {
    query.set(key, value);
  }
}
