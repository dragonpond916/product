export type CreditGrade = 1 | 2 | 3 | 4 | 5 | 6 | 7 | 8 | 9 | 10;

export type ReportSort =
  | "ISSUED_AT_ASC"
  | "ISSUED_AT_DESC"
  | "CREDIT_SCORE_ASC"
  | "CREDIT_SCORE_DESC";

export type ReportSearchCondition = {
  keyword: string;
  grade: CreditGrade | "";
  issuedFrom: string;
  issuedTo: string;
  sort: ReportSort;
  page: number;
  size: number;
};

export type HistorySearchCondition = {
  page: number;
  size: number;
};

export type CreditReportSummary = {
  reportId: string;
  title: string;
  creditGrade: CreditGrade;
  creditScore: number;
  totalDebtAmount: number;
  creditCardLimitUsageRate: number;
  recentDelinquencyCount: number;
  issuerName: string;
  issuedAt: string;
};

export type CreditReportDetail = CreditReportSummary & {
  maskedPersonalIdentifier: string;
  scoreDescription: string;
  riskComment: string;
};

export type ReportViewHistory = CreditReportSummary & {
  historyId: string;
  viewedAt: string;
};
