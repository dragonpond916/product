export const routes = {
  login: "/login",
  signup: "/signup",
  reports: "/reports",
  histories: "/mypage/histories",
  reportDetail: (reportId: string) => `/reports/${reportId}`,
} as const;
