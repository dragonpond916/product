import type { PageResponse } from "@/types/pagination";
import type {
  CreditGrade,
  CreditReportDetail,
  CreditReportSummary,
  HistorySearchCondition,
  ReportSearchCondition,
  ReportSort,
  ReportViewHistory,
} from "@/types/report";

const issuerNames = [
  "서울신용평가",
  "한국크레딧데이터",
  "대한금융인증",
  "한빛신용정보",
  "미래평가센터",
];

const reportTitles = [
  "정기 신용평가 리포트",
  "개인 신용 종합 분석",
  "금융 거래 안정성 진단",
  "상환 이력 기반 신용 리포트",
  "신용 점수 변동 분석",
];

const creditReports = createMockCreditReports();
const viewHistories = createMockViewHistories(creditReports);

export async function fetchCreditReports(condition: ReportSearchCondition) {
  await waitForMockApi();

  return searchCreditReports(condition);
}

export async function fetchCreditReportDetail(reportId: string) {
  await waitForMockApi();

  return getCreditReportDetail(reportId);
}

export async function fetchReportViewHistories(condition: HistorySearchCondition) {
  await waitForMockApi();

  return searchReportViewHistories(condition);
}

export function searchCreditReports(condition: ReportSearchCondition) {
  const filteredReports = filterCreditReports(condition);
  const sortedReports = sortCreditReports(filteredReports, condition.sort);

  return paginate(sortedReports, condition.page, condition.size);
}

export function getCreditReportDetail(reportId: string): CreditReportDetail | null {
  const report = creditReports.find((item) => item.reportId === reportId);

  if (!report) {
    return null;
  }

  return {
    ...report,
    creditCardLimitUsageRate: createCreditCardLimitUsageRate(report.creditGrade, report.reportId),
    maskedPersonalIdentifier: "900101-1******",
    recentDelinquencyCount: createRecentDelinquencyCount(report.creditGrade, report.reportId),
    riskComment: createRiskComment(report.creditGrade),
    scoreDescription: createScoreDescription(report.creditScore),
    totalDebtAmount: createTotalDebtAmount(report.creditGrade, report.reportId),
  };
}

export function searchReportViewHistories(condition: HistorySearchCondition) {
  return paginate(viewHistories, condition.page, condition.size);
}

function filterCreditReports(condition: ReportSearchCondition) {
  const keyword = condition.keyword.trim().toLowerCase();

  return creditReports.filter((report) => {
    const matchedKeyword =
      keyword.length === 0 ||
      report.title.toLowerCase().includes(keyword) ||
      report.issuerName.toLowerCase().includes(keyword);
    const matchedGrade = condition.grade === "" || report.creditGrade === condition.grade;
    const matchedIssuedFrom =
      condition.issuedFrom.length === 0 || report.issuedAt >= condition.issuedFrom;
    const matchedIssuedTo = condition.issuedTo.length === 0 || report.issuedAt <= condition.issuedTo;

    return matchedKeyword && matchedGrade && matchedIssuedFrom && matchedIssuedTo;
  });
}

function sortCreditReports(reports: CreditReportSummary[], sort: ReportSort) {
  const sortedReports = [...reports];

  sortedReports.sort((left, right) => {
    if (sort === "ISSUED_AT_ASC") {
      return left.issuedAt.localeCompare(right.issuedAt);
    }

    if (sort === "ISSUED_AT_DESC") {
      return right.issuedAt.localeCompare(left.issuedAt);
    }

    if (sort === "CREDIT_SCORE_ASC") {
      return left.creditScore - right.creditScore;
    }

    return right.creditScore - left.creditScore;
  });

  return sortedReports;
}

function paginate<T>(items: T[], page: number, size: number): PageResponse<T> {
  const startIndex = (page - 1) * size;
  const content = items.slice(startIndex, startIndex + size);
  const totalPages = Math.max(Math.ceil(items.length / size), 1);

  return {
    content,
    page,
    size,
    totalElements: items.length,
    totalPages,
  };
}

function createMockCreditReports() {
  const reports: CreditReportSummary[] = [];

  for (let index = 1; index <= 60; index += 1) {
    const grade = (((index - 1) % 10) + 1) as CreditGrade;
    const issuerName = issuerNames[(index - 1) % issuerNames.length];
    const title = `${reportTitles[(index - 1) % reportTitles.length]} ${String(index).padStart(2, "0")}`;
    const issuedAt = createIssuedAt(index);
    const creditScore = createCreditScore(grade, index);

    reports.push({
      creditGrade: grade,
      creditScore,
      issuedAt,
      issuerName,
      reportId: `CR-${String(index).padStart(5, "0")}`,
      title,
    });
  }

  return reports;
}

function createMockViewHistories(reports: CreditReportSummary[]) {
  const histories: ReportViewHistory[] = [];
  const historyReportIndexes = [0, 2, 0, 4, 8, 2, 10, 12, 0, 16, 19, 2, 22, 25, 0, 28, 31, 34];

  for (let index = 0; index < historyReportIndexes.length; index += 1) {
    const report = reports[historyReportIndexes[index]];

    histories.push({
      ...report,
      historyId: `VH-${String(index + 1).padStart(5, "0")}`,
      viewedAt: createViewedAt(index),
    });
  }

  return histories;
}

function createCreditScore(grade: CreditGrade, index: number) {
  const baseScore = 960 - (grade - 1) * 58;
  const variation = (index * 11) % 37;

  return Math.max(baseScore - variation, 120);
}

function createTotalDebtAmount(grade: CreditGrade, reportId: string) {
  const index = getReportIndex(reportId);
  const baseAmount = grade * 4_800_000;
  const variation = (index % 9) * 1_350_000;

  return baseAmount + variation;
}

function createCreditCardLimitUsageRate(grade: CreditGrade, reportId: string) {
  const index = getReportIndex(reportId);
  const baseRate = 12 + grade * 6;
  const variation = (index * 5) % 18;

  return Math.min(baseRate + variation, 96);
}

function createRecentDelinquencyCount(grade: CreditGrade, reportId: string) {
  const index = getReportIndex(reportId);

  if (grade <= 3) {
    return index % 11 === 0 ? 1 : 0;
  }

  if (grade <= 7) {
    return index % 5 === 0 ? 2 : index % 3 === 0 ? 1 : 0;
  }

  return index % 2 === 0 ? 3 : 2;
}

function createIssuedAt(index: number) {
  const month = ((index - 1) % 12) + 1;
  const day = ((index * 3) % 27) + 1;

  return `2026-${String(month).padStart(2, "0")}-${String(day).padStart(2, "0")}`;
}

function createViewedAt(index: number) {
  const day = 12 - Math.floor(index / 4);
  const hour = 18 - (index % 6);
  const minute = (index * 7) % 60;

  return `2026-06-${String(day).padStart(2, "0")} ${String(hour).padStart(2, "0")}:${String(
    minute,
  ).padStart(2, "0")}`;
}

function createScoreDescription(score: number) {
  if (score >= 850) {
    return "우수한 상환 이력과 낮은 연체 위험이 확인됩니다.";
  }

  if (score >= 700) {
    return "전반적으로 안정적인 신용 상태입니다.";
  }

  if (score >= 550) {
    return "일부 지표에서 변동성이 있어 추적이 필요합니다.";
  }

  return "최근 거래 안정성 개선 여부를 확인해야 합니다.";
}

function createRiskComment(grade: CreditGrade) {
  if (grade <= 3) {
    return "낮은 위험군";
  }

  if (grade <= 7) {
    return "보통 위험군";
  }

  return "주의 위험군";
}

function getReportIndex(reportId: string) {
  return Number(reportId.replace("CR-", "")) || 1;
}

function waitForMockApi() {
  return new Promise((resolve) => {
    window.setTimeout(resolve, 180);
  });
}
