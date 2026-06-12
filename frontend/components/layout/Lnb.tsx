"use client";

import Link from "next/link";
import { usePathname } from "next/navigation";
import { routes } from "@/lib/routes/routes";
import { useLayoutStore } from "@/stores/useLayoutStore";
import styles from "./Lnb.module.css";

const menus = [
  { href: routes.reports, label: "리포트 목록" },
  { href: routes.histories, label: "조회 이력" },
];

export function Lnb() {
  const pathname = usePathname();
  const isLnbOpen = useLayoutStore((state) => state.isLnbOpen);
  const closeLnb = useLayoutStore((state) => state.closeLnb);
  const lnbClassName = isLnbOpen ? `${styles.lnb} ${styles.open}` : styles.lnb;

  return (
    <aside className={lnbClassName}>
      <nav className={styles.nav} aria-label="주 메뉴">
        {menus.map((menu) => {
          const isActive =
            menu.href === routes.reports
              ? pathname.startsWith(routes.reports)
              : pathname === menu.href;

          return (
            <Link
              aria-current={isActive ? "page" : undefined}
              className={isActive ? styles.activeLink : styles.link}
              href={menu.href}
              key={menu.href}
              onClick={closeLnb}
            >
              {menu.label}
            </Link>
          );
        })}
      </nav>
    </aside>
  );
}
