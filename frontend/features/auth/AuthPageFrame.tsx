import type { ReactNode } from "react";
import styles from "./AuthPageFrame.module.css";

type AuthPageFrameProps = {
  children: ReactNode;
};

export function AuthPageFrame({ children }: AuthPageFrameProps) {
  return (
    <main className={styles.page}>
      {children}
    </main>
  );
}
