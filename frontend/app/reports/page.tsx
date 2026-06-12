import { parseReportSearchParams, ReportsView } from "@/features/reports";

type ReportsPageProps = {
  searchParams: Promise<Record<string, string | string[] | undefined>>;
};

export default async function ReportsPage({ searchParams }: ReportsPageProps) {
  const condition = parseReportSearchParams(await searchParams);

  return <ReportsView condition={condition} />;
}
