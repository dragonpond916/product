import type { Metadata } from "next";
import "./globals.css";

export const metadata: Metadata = {
  title: "Product",
  description: "Credit report management service",
};

type RootLayoutProps = {
  children: React.ReactNode;
};

export default function RootLayout({ children }: RootLayoutProps) {
  return (
    <html lang="ko">
      <body>{children}</body>
    </html>
  );
}
