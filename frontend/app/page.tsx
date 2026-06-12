import { redirect } from "next/navigation";
import { routes } from "@/lib/routes/routes";

export default function HomePage() {
  redirect(`${routes.reports}?page=1`);
}
