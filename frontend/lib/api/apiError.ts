import axios, { type AxiosError } from "axios";
import type { ErrorResponse } from "@/types/auth";

const DEFAULT_ERROR_MESSAGE = "요청 처리 중 오류가 발생했습니다.";

export class ApiError extends Error {
  readonly code: string;
  readonly status: number;

  constructor(status: number, code: string, message: string) {
    super(message);
    this.name = "ApiError";
    this.status = status;
    this.code = code;
  }
}

export function toApiError(error: unknown) {
  if (error instanceof ApiError) {
    return error;
  }

  if (axios.isAxiosError<ErrorResponse>(error)) {
    return toApiErrorFromAxios(error);
  }

  if (error instanceof Error) {
    return new ApiError(0, "UNKNOWN_ERROR", error.message);
  }

  return new ApiError(0, "UNKNOWN_ERROR", DEFAULT_ERROR_MESSAGE);
}

function toApiErrorFromAxios(error: AxiosError<ErrorResponse>) {
  const status = error.response?.status ?? 0;
  const code = error.response?.data?.code ?? "HTTP_REQUEST_FAILED";
  const message = error.response?.data?.message ?? DEFAULT_ERROR_MESSAGE;

  return new ApiError(status, code, message);
}
