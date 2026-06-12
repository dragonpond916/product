"use client";

import Link from "next/link";
import { Button } from "@/components/ui";
import { routes } from "@/lib/routes/routes";
import { useLayoutStore } from "@/stores/useLayoutStore";
import styles from "./Header.module.css";

export function Header() {
  const toggleLnb = useLayoutStore((state) => state.toggleLnb);

  return (
    <header className={styles.header}>
      <div className={styles.leftArea}>
        <button aria-label="메뉴 열기" className={styles.menuButton} onClick={toggleLnb}>
          <span />
          <span />
          <span />
        </button>
        <Link className={styles.logo} href={routes.reports}>
          Product
        </Link>
      </div>
      <div className={styles.rightArea}>
        <Link className={styles.userLink} href={routes.histories}>
          user@product.test
        </Link>
        <Button size="sm" variant="secondary">
          로그아웃
        </Button>
      </div>
    </header>
  );
}
