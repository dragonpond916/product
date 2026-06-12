import { Button, DateRangePicker, Input, Select } from "@/components/ui";
import Link from "next/link";
import type { ReportSearchCondition } from "@/types/report";
import styles from "./ReportSearchForm.module.css";

const gradeOptions = [
  { label: "전체", value: "" },
  { label: "1등급", value: "1" },
  { label: "2등급", value: "2" },
  { label: "3등급", value: "3" },
  { label: "4등급", value: "4" },
  { label: "5등급", value: "5" },
  { label: "6등급", value: "6" },
  { label: "7등급", value: "7" },
  { label: "8등급", value: "8" },
  { label: "9등급", value: "9" },
  { label: "10등급", value: "10" },
];

type ReportSearchFormProps = {
  condition: ReportSearchCondition;
};

export function ReportSearchForm({ condition }: ReportSearchFormProps) {
  return (
    <form action="/reports" className={styles.form} method="get">
      <Input
        defaultValue={condition.keyword}
        label="검색어"
        name="keyword"
        placeholder="리포트 제목 또는 발급기관명"
      />
      <Select
        defaultValue={String(condition.grade)}
        label="신용등급"
        name="grade"
        options={gradeOptions}
      />
      <DateRangePicker
        fromName="issuedFrom"
        fromValue={condition.issuedFrom}
        label="발급일 기간"
        toName="issuedTo"
        toValue={condition.issuedTo}
      />
      <input name="sort" type="hidden" value={condition.sort} />
      <input name="page" type="hidden" value="1" />
      <input name="size" type="hidden" value={condition.size} />
      <div className={styles.actions}>
        <Button type="submit">검색</Button>
        <Link className={styles.resetLink} href="/reports?page=1">
          초기화
        </Link>
      </div>
    </form>
  );
}
