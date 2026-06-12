"use client";

import Link from "next/link";
import { Button, Input } from "@/components/ui";
import { routes } from "@/lib/routes/routes";
import styles from "./AuthForm.module.css";

export function SignupForm() {
  function handleSubmit(event: React.FormEvent<HTMLFormElement>) {
    event.preventDefault();
  }

  return (
    <form className={styles.form} onSubmit={handleSubmit}>
      <div className={styles.heading}>
        <h1>회원가입</h1>
        <p>이메일과 비밀번호로 계정을 생성합니다.</p>
      </div>
      <Input label="이메일" name="email" placeholder="user@product.test" type="email" />
      <Input
        label="비밀번호"
        name="password"
        placeholder="영문, 숫자, 특수문자 포함 8자 이상"
        type="password"
      />
      <Input label="비밀번호 확인" name="passwordConfirm" placeholder="비밀번호 재입력" type="password" />
      <Button type="submit">회원가입</Button>
      <div className={styles.footer}>
        <span>이미 계정이 있으신가요?</span>
        <Link href={routes.login}>로그인</Link>
      </div>
    </form>
  );
}
