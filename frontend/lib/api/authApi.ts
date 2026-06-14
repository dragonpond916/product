import type {
  AuthTokens,
  LoginRequest,
  LogoutResponse,
  Member,
  SignUpRequest,
} from "@/types/auth";
import { httpClient, reissueAccessToken } from "./httpClient";

export async function signUp(request: SignUpRequest) {
  const response = await httpClient.post<Member>("/auth/signup", request, {
    skipAuthHeader: true,
    skipAuthRefresh: true,
  });

  return response.data;
}

export async function login(request: LoginRequest) {
  const response = await httpClient.post<AuthTokens>("/auth/login", request, {
    skipAuthHeader: true,
    skipAuthRefresh: true,
  });

  return response.data;
}

export async function reissue() {
  return reissueAccessToken();
}

export async function logout() {
  const response = await httpClient.post<LogoutResponse>("/auth/logout", undefined, {
    skipAuthRefresh: true,
  });

  return response.data;
}
