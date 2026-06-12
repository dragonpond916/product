import type { ReactNode } from "react";
import styles from "./Table.module.css";

export type TableColumn<Row> = {
  align?: "left" | "center" | "right";
  header: string;
  key: string;
  render: (row: Row) => ReactNode;
  width?: string;
};

type TableProps<Row> = {
  columns: TableColumn<Row>[];
  emptyMessage?: string;
  rowKey: (row: Row) => string;
  rows: Row[];
};

export function Table<Row>({
  columns,
  emptyMessage = "조회 결과가 없습니다.",
  rowKey,
  rows,
}: TableProps<Row>) {
  if (rows.length === 0) {
    return <div className={styles.empty}>{emptyMessage}</div>;
  }

  return (
    <div className={styles.tableScroll}>
      <table className={styles.table}>
        <thead>
          <tr>
            {columns.map((column) => (
              <th
                className={styles[column.align ?? "left"]}
                key={column.key}
                style={{ width: column.width }}
              >
                {column.header}
              </th>
            ))}
          </tr>
        </thead>
        <tbody>
          {rows.map((row) => (
            <tr key={rowKey(row)}>
              {columns.map((column) => (
                <td className={styles[column.align ?? "left"]} key={column.key}>
                  {column.render(row)}
                </td>
              ))}
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
}
