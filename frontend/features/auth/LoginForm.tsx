"use client";

import Link from "next/link";
import { Button, Input } from "@/components/ui";
import { routes } from "@/lib/routes/routes";
import styles from "./AuthForm.module.css";

export function LoginForm() {
  function handleSubmit(event: React.FormEvent<HTMLFormElement>) {
    event.preventDefault();
  }

  return (
    <form className={styles.form} onSubmit={handleSubmit}>
      <div className={styles.heading}>
        <h1>로그인</h1>
        <p>신용평가정보 리포트 조회를 시작합니다.</p>
      </div>
      <Input label="이메일" name="email" placeholder="user@product.test" type="email" />
      <Input label="비밀번호" name="password" placeholder="8자 이상" type="password" />
      <Button type="submit">로그인</Button>
      <div className={styles.footer}>
        <span>계정이 없으신가요?</span>
        <Link href={routes.signup}>회원가입</Link>
      </div>
    </form>
  );
}
