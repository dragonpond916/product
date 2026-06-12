import type { SelectHTMLAttributes } from "react";
import styles from "./Select.module.css";

export type SelectOption = {
  label: string;
  value: string;
};

type SelectProps = SelectHTMLAttributes<HTMLSelectElement> & {
  label?: string;
  options: SelectOption[];
};

export function Select({ className, id, label, options, ...props }: SelectProps) {
  const selectId = id ?? props.name;
  const selectClassName = [styles.select, className].filter(Boolean).join(" ");

  return (
    <label className={styles.field} htmlFor={selectId}>
      {label ? <span className={styles.label}>{label}</span> : null}
      <select className={selectClassName} id={selectId} {...props}>
        {options.map((option) => (
          <option key={option.value} value={option.value}>
            {option.label}
          </option>
        ))}
      </select>
    </label>
  );
}
