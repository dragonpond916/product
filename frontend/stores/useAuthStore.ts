"use client";

import { create } from "zustand";
import type { AuthTokens } from "@/types/auth";

type AuthStatus = "anonymous" | "authenticated" | "checking";

type AuthState = {
  accessToken: string | null;
  accessTokenExpiresAt: string | null;
  email: string | null;
  status: AuthStatus;
  clearAuth: () => void;
  markChecking: () => void;
  setAuthenticated: (tokens: AuthTokens, email?: string | null) => void;
  setTokens: (tokens: AuthTokens) => void;
};

export const useAuthStore = create<AuthState>((set) => ({
  accessToken: null,
  accessTokenExpiresAt: null,
  email: null,
  status: "anonymous",
  clearAuth: () =>
    set({
      accessToken: null,
      accessTokenExpiresAt: null,
      email: null,
      status: "anonymous",
    }),
  markChecking: () => set({ status: "checking" }),
  setAuthenticated: (tokens, email) =>
    set((state) => ({
      accessToken: tokens.accessToken,
      accessTokenExpiresAt: tokens.accessTokenExpiresAt,
      email: email ?? state.email,
      status: "authenticated",
    })),
  setTokens: (tokens) =>
    set({
      accessToken: tokens.accessToken,
      accessTokenExpiresAt: tokens.accessTokenExpiresAt,
      status: "authenticated",
    }),
}));
