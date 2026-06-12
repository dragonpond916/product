import { HistoriesView, parseHistorySearchParams } from "@/features/histories";

type HistoriesPageProps = {
  searchParams: Promise<Record<string, string | string[] | undefined>>;
};

export default async function HistoriesPage({ searchParams }: HistoriesPageProps) {
  const condition = parseHistorySearchParams(await searchParams);

  return <HistoriesView condition={condition} />;
}
