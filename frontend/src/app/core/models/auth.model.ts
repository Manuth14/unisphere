export interface LoginRequest {
  email: string;
  password: string;
}

export interface LoginResponse {
  userId: string;
  firstName: string;
  lastName: string;
  email: string;
  role: string;
  accessToken: string;
  tokenType: string;
  expiresIn: number;
}

export interface CurrentUser {
  userId: string;
  firstName: string;
  lastName: string;
  email: string;
  role: string;
}
