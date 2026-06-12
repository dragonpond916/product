import Link from "next/link";
import styles from "./Pagination.module.css";

type PaginationProps = {
  currentPage: number;
  getPageHref: (page: number) => string;
  totalPages: number;
};

export function Pagination({ currentPage, getPageHref, totalPages }: PaginationProps) {
  if (totalPages <= 1) {
    return null;
  }

  const pages = createPageNumbers(currentPage, totalPages);
  const previousPage = Math.max(currentPage - 1, 1);
  const nextPage = Math.min(currentPage + 1, totalPages);

  return (
    <nav aria-label="페이지 이동" className={styles.pagination}>
      <Link
        aria-disabled={currentPage === 1}
        className={styles.pageLink}
        href={getPageHref(previousPage)}
      >
        이전
      </Link>
      {pages.map((page) => (
        <Link
          aria-current={page === currentPage ? "page" : undefined}
          className={page === currentPage ? styles.activePage : styles.pageLink}
          href={getPageHref(page)}
          key={page}
        >
          {page}
        </Link>
      ))}
      <Link
        aria-disabled={currentPage === totalPages}
        className={styles.pageLink}
        href={getPageHref(nextPage)}
      >
        다음
      </Link>
    </nav>
  );
}

function createPageNumbers(currentPage: number, totalPages: number) {
  const startPage = Math.max(currentPage - 2, 1);
  const endPage = Math.min(startPage + 4, totalPages);
  const pages: number[] = [];

  for (let page = startPage; page <= endPage; page += 1) {
    pages.push(page);
  }

  return pages;
}
