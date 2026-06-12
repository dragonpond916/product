import type { ReactNode } from "react";
import styles from "./Badge.module.css";

type BadgeTone = "blue" | "green" | "yellow" | "red" | "gray";

type BadgeProps = {
  children: ReactNode;
  tone?: BadgeTone;
};

export function Badge({ children, tone = "gray" }: BadgeProps) {
  return <span className={[styles.badge, styles[tone]].join(" ")}>{children}</span>;
}
