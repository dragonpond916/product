"use client";

import type { FormEvent } from "react";
import Link from "next/link";
import { useRouter } from "next/navigation";
import { useState } from "react";
import { Button, Input } from "@/components/ui";
import { login as requestLogin, toApiError } from "@/lib/api";
import { routes } from "@/lib/routes/routes";
import { useAuthStore } from "@/stores/useAuthStore";
import styles from "./AuthForm.module.css";

export function LoginForm() {
  const router = useRouter();
  const setAuthenticated = useAuthStore((state) => state.setAuthenticated);
  const [errorMessage, setErrorMessage] = useState("");
  const [isSubmitting, setIsSubmitting] = useState(false);

  async function handleSubmit(event: FormEvent<HTMLFormElement>) {
    event.preventDefault();

    const formData = new FormData(event.currentTarget);
    const email = String(formData.get("email") ?? "").trim();
    const password = String(formData.get("password") ?? "");

    setErrorMessage("");
    setIsSubmitting(true);

    try {
      const tokens = await requestLogin({ email, password });
      setAuthenticated(tokens, email);
      router.replace(`${routes.reports}?page=1`);
    } catch (error) {
      setErrorMessage(toApiError(error).message);
    } finally {
      setIsSubmitting(false);
    }
  }

  return (
    <form className={styles.form} onSubmit={handleSubmit}>
      <div className={styles.heading}>
        <h1>로그인</h1>
        <p>신용평가정보 리포트 조회를 시작합니다.</p>
      </div>
      <Input
        autoComplete="email"
        label="이메일"
        name="email"
        placeholder="user@product.test"
        required
        type="email"
      />
      <Input
        autoComplete="current-password"
        label="비밀번호"
        name="password"
        placeholder="8자 이상"
        required
        type="password"
      />
      {errorMessage ? <p className={styles.errorMessage}>{errorMessage}</p> : null}
      <Button disabled={isSubmitting} type="submit">
        {isSubmitting ? "로그인 중" : "로그인"}
      </Button>
      <div className={styles.footer}>
        <span>계정이 없으신가요?</span>
        <Link href={routes.signup}>회원가입</Link>
      </div>
    </form>
  );
}
