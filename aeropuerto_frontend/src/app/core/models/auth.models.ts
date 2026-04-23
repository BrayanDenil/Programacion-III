export interface LoginRequest {
  email: string;
  password: string;
  rol: string;
}

export interface RegisterRequest {
  pasaporte: string;
  nombreCompleto: string;
  fechaNacimiento?: string;
  nacionalidad?: string;
  email: string;
  codigoArea?: string;
  telefono?: string;
  telefonoEmergencia?: string;
  direccion?: string;
  password: string;
}

export interface LoginResponse {
  accessToken: string;
  refreshToken: string;
  tokenType: string;
  expiresIn: number;
  nombreCompleto: string;
  roles: string[];
}

export interface RefreshTokenRequest {
  refreshToken: string;
}

export interface RefreshTokenResponse {
  accessToken: string;
  refreshToken: string;
  tokenType?: string;
  expiresIn?: number;
  nombreCompleto?: string;
  roles?: string[];
}
export interface UsuarioAdminResponse {
  id: number;
  nombre: string;
  email: string;
  rol: string;
  estado: boolean;
}

export interface VerificarCorreoRequest {
  token: string;
}

export interface ReenviarTokenRequest {
  email: string;
}

export interface SolicitarRecuperacionRequest {
  email: string;
}

export interface ResetPasswordRequest {
  token: string;
  nuevaPassword: string;
}

export interface AsignarRolRequest {
  rol: string;
}

export interface CambiarEstadoUsuarioRequest {
  estado: boolean;
}

export interface AuthResponse {
  accessToken: string;
  refreshToken: string;
  tokenType: string;
  expiresIn: number;
  nombreCompleto: string;
  roles: string[];
}

export interface MeResponse {
  id: number;
  nombre: string;
  email: string;
  roles: string[];
  estado: boolean;
}
