"use client";

import { usePathname, useRouter, useSearchParams } from "next/navigation";
import { Select } from "@/components/ui";
import type { ReportSort } from "@/types/report";

const sortOptions = [
  { label: "발급일 최신순", value: "ISSUED_AT_DESC" },
  { label: "발급일 오래된순", value: "ISSUED_AT_ASC" },
  { label: "신용점수 높은순", value: "CREDIT_SCORE_DESC" },
  { label: "신용점수 낮은순", value: "CREDIT_SCORE_ASC" },
];

type ReportSortSelectProps = {
  value: ReportSort;
};

export function ReportSortSelect({ value }: ReportSortSelectProps) {
  const pathname = usePathname();
  const router = useRouter();
  const searchParams = useSearchParams();

  function handleSortChange(nextSort: string) {
    const params = new URLSearchParams(searchParams.toString());

    params.set("sort", nextSort);
    params.set("page", "1");
    router.push(`${pathname}?${params.toString()}`);
  }

  return (
    <Select
      aria-label="정렬 방법"
      name="sort"
      onChange={(event) => handleSortChange(event.target.value)}
      options={sortOptions}
      value={value}
    />
  );
}
