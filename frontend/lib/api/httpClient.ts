import axios from "axios";
import { useAuthStore } from "@/stores/useAuthStore";
import type { AuthTokens } from "@/types/auth";
import { toApiError } from "./apiError";

declare module "axios" {
  export interface AxiosRequestConfig {
    retryAttempted?: boolean;
    skipAuthHeader?: boolean;
    skipAuthRefresh?: boolean;
  }

  export interface InternalAxiosRequestConfig {
    retryAttempted?: boolean;
    skipAuthHeader?: boolean;
    skipAuthRefresh?: boolean;
  }
}

const API_BASE_URL = "/api";
const AUTHORIZATION_PREFIX = "Bearer ";
const LOGIN_PATH = "/login";

const rawHttpClient = axios.create({
  baseURL: API_BASE_URL,
  withCredentials: true,
});

export const httpClient = axios.create({
  baseURL: API_BASE_URL,
  withCredentials: true,
});

let reissuePromise: Promise<AuthTokens> | null = null;

httpClient.interceptors.request.use((config) => {
  const accessToken = useAuthStore.getState().accessToken;

  if (accessToken && !config.skipAuthHeader) {
    config.headers.Authorization = `${AUTHORIZATION_PREFIX}${accessToken}`;
  }

  return config;
});

httpClient.interceptors.response.use(
  (response) => response,
  async (error) => {
    const status = error.response?.status;
    const originalConfig = error.config;

    if (
      status !== 401 ||
      !originalConfig ||
      originalConfig.retryAttempted ||
      originalConfig.skipAuthRefresh
    ) {
      return Promise.reject(toApiError(error));
    }

    originalConfig.retryAttempted = true;

    try {
      const tokens = await reissueAccessToken();
      useAuthStore.getState().setTokens(tokens);
      originalConfig.headers.Authorization = `${AUTHORIZATION_PREFIX}${tokens.accessToken}`;

      return httpClient(originalConfig);
    } catch (reissueError) {
      useAuthStore.getState().clearAuth();
      redirectToLogin();

      return Promise.reject(toApiError(reissueError));
    }
  },
);

export async function reissueAccessToken() {
  if (!reissuePromise) {
    reissuePromise = rawHttpClient
      .post<AuthTokens>("/auth/reissue")
      .then((response) => response.data)
      .finally(() => {
        reissuePromise = null;
      });
  }

  return reissuePromise;
}

export function redirectToLogin() {
  if (typeof window === "undefined") {
    return;
  }

  if (window.location.pathname !== LOGIN_PATH) {
    window.location.href = LOGIN_PATH;
  }
}
