import { Badge } from "@/components/ui";
import type { CreditGrade } from "@/types/report";

type CreditGradeBadgeProps = {
  grade: CreditGrade;
};

export function CreditGradeBadge({ grade }: CreditGradeBadgeProps) {
  const tone = grade <= 3 ? "green" : grade <= 7 ? "yellow" : "red";

  return <Badge tone={tone}>{grade}등급</Badge>;
}
