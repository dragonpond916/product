import type { ReactNode } from "react";
import Link from "next/link";
import { routes } from "@/lib/routes/routes";
import styles from "./AuthPageFrame.module.css";

type AuthPageFrameProps = {
  children: ReactNode;
};

export function AuthPageFrame({ children }: AuthPageFrameProps) {
  return (
    <main className={styles.page}>
      <Link className={styles.brand} href={routes.reports}>
        Product
      </Link>
      {children}
    </main>
  );
}
