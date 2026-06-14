"use client";

import type { FormEvent } from "react";
import Link from "next/link";
import { useRouter } from "next/navigation";
import { useState } from "react";
import { Button, Input } from "@/components/ui";
import { login as requestLogin, signUp, toApiError } from "@/lib/api";
import { routes } from "@/lib/routes/routes";
import { useAuthStore } from "@/stores/useAuthStore";
import styles from "./AuthForm.module.css";

export function SignupForm() {
  const router = useRouter();
  const setAuthenticated = useAuthStore((state) => state.setAuthenticated);
  const [errorMessage, setErrorMessage] = useState("");
  const [isSubmitting, setIsSubmitting] = useState(false);

  async function handleSubmit(event: FormEvent<HTMLFormElement>) {
    event.preventDefault();

    const formData = new FormData(event.currentTarget);
    const email = String(formData.get("email") ?? "").trim();
    const password = String(formData.get("password") ?? "");
    const passwordConfirm = String(formData.get("passwordConfirm") ?? "");

    if (password !== passwordConfirm) {
      setErrorMessage("비밀번호 확인이 일치하지 않습니다.");
      return;
    }

    setErrorMessage("");
    setIsSubmitting(true);

    try {
      await signUp({ email, password });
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
        <h1>회원가입</h1>
        <p>이메일과 비밀번호로 계정을 생성합니다.</p>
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
        autoComplete="new-password"
        label="비밀번호"
        name="password"
        placeholder="영문, 숫자, 특수문자 포함 8자 이상"
        required
        type="password"
      />
      <Input
        autoComplete="new-password"
        label="비밀번호 확인"
        name="passwordConfirm"
        placeholder="비밀번호 재입력"
        required
        type="password"
      />
      {errorMessage ? <p className={styles.errorMessage}>{errorMessage}</p> : null}
      <Button disabled={isSubmitting} type="submit">
        {isSubmitting ? "가입 처리 중" : "회원가입"}
      </Button>
      <div className={styles.footer}>
        <span>이미 계정이 있으신가요?</span>
        <Link href={routes.login}>로그인</Link>
      </div>
    </form>
  );
}
