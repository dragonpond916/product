import { Input } from "./Input";
import styles from "./DateRangePicker.module.css";

type DateRangePickerProps = {
  fromName: string;
  fromValue?: string;
  label?: string;
  toName: string;
  toValue?: string;
};

export function DateRangePicker({
  fromName,
  fromValue,
  label,
  toName,
  toValue,
}: DateRangePickerProps) {
  return (
    <div className={styles.field}>
      {label ? <span className={styles.label}>{label}</span> : null}
      <div className={styles.range}>
        <Input aria-label="시작일" defaultValue={fromValue} name={fromName} type="date" />
        <span className={styles.separator}>~</span>
        <Input aria-label="종료일" defaultValue={toValue} name={toName} type="date" />
      </div>
    </div>
  );
}
