"use client";

import type { ReactNode } from "react";
import { useLayoutStore } from "@/stores/useLayoutStore";
import { Header } from "./Header";
import { Lnb } from "./Lnb";
import styles from "./AppShell.module.css";

type AppShellProps = {
  children: ReactNode;
};

export function AppShell({ children }: AppShellProps) {
  const isLnbOpen = useLayoutStore((state) => state.isLnbOpen);
  const closeLnb = useLayoutStore((state) => state.closeLnb);

  return (
    <div className={styles.shell}>
      <Header />
      <div className={styles.body}>
        <Lnb />
        {isLnbOpen ? (
          <button aria-label="메뉴 닫기" className={styles.backdrop} onClick={closeLnb} />
        ) : null}
        <main className={styles.content}>{children}</main>
      </div>
    </div>
  );
}
