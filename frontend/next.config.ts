import type { NextConfig } from "next";

const displayApiBaseUrl = process.env.DISPLAY_API_BASE_URL ?? "http://localhost:8080";

const nextConfig: NextConfig = {
  async rewrites() {
    return [
      {
        source: "/api/:path*",
        destination: `${displayApiBaseUrl}/api/:path*`,
      },
    ];
  },
};

export default nextConfig;
