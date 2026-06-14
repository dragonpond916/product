export type AuthTokens = {
  accessToken: string;
  accessTokenExpiresAt: string;
};

export type LoginRequest = {
  email: string;
  password: string;
};

export type SignUpRequest = {
  email: string;
  password: string;
};

export type Member = {
  memberId: number;
  email: string;
  role: string;
  createdAt: string;
};

export type LogoutResponse = {
  success: boolean;
};

export type ErrorResponse = {
  code: string;
  message: string;
  occurredAt: string;
};
