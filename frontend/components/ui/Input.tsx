import type { InputHTMLAttributes } from "react";
import styles from "./Input.module.css";

type InputProps = InputHTMLAttributes<HTMLInputElement> & {
  label?: string;
  error?: string;
};

export function Input({ className, error, id, label, ...props }: InputProps) {
  const inputId = id ?? props.name;
  const inputClassName = [styles.input, error ? styles.invalid : "", className]
    .filter(Boolean)
    .join(" ");

  return (
    <label className={styles.field} htmlFor={inputId}>
      {label ? <span className={styles.label}>{label}</span> : null}
      <input className={inputClassName} id={inputId} {...props} />
      {error ? <span className={styles.error}>{error}</span> : null}
    </label>
  );
}
