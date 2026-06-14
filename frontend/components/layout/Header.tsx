"use client";

import Link from "next/link";
import { useRouter } from "next/navigation";
import { useState } from "react";
import { Button } from "@/components/ui";
import { logout as requestLogout } from "@/lib/api";
import { routes } from "@/lib/routes/routes";
import { useAuthStore } from "@/stores/useAuthStore";
import { useLayoutStore } from "@/stores/useLayoutStore";
import styles from "./Header.module.css";

export function Header() {
  const router = useRouter();
  const email = useAuthStore((state) => state.email);
  const clearAuth = useAuthStore((state) => state.clearAuth);
  const toggleLnb = useLayoutStore((state) => state.toggleLnb);
  const [isLoggingOut, setIsLoggingOut] = useState(false);

  async function handleLogout() {
    setIsLoggingOut(true);

    try {
      await requestLogout();
    } finally {
      clearAuth();
      setIsLoggingOut(false);
      router.replace(routes.login);
    }
  }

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
          {email ?? "내 계정"}
        </Link>
        <Button disabled={isLoggingOut} onClick={handleLogout} size="sm" variant="secondary">
          {isLoggingOut ? "처리 중" : "로그아웃"}
        </Button>
      </div>
    </header>
  );
}
