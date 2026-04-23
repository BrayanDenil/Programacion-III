import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable, tap } from 'rxjs';
import { Router } from '@angular/router';
import { environment } from '../../../environments/environment';

import {
  AsignarRolRequest,
  CambiarEstadoUsuarioRequest,
  LoginRequest,
  LoginResponse,
  MeResponse,
  RefreshTokenRequest,
  RefreshTokenResponse,
  RegisterRequest,
  ReenviarTokenRequest,
  ResetPasswordRequest,
  SolicitarRecuperacionRequest,
  VerificarCorreoRequest,
  UsuarioAdminResponse
} from '../models/auth.models';

import { TokenService } from './token.service';

@Injectable({ providedIn: 'root' })
export class AuthService {

  private http = inject(HttpClient);
  private tokenService = inject(TokenService);
  private router = inject(Router);


 private api = `${environment.apiBaseUrl}/api`;


  login(payload: LoginRequest): Observable<LoginResponse> {
    return this.http.post<LoginResponse>(`${this.api}/auth/login`, payload).pipe(
      tap((res) => this.tokenService.saveSession(res))
    );
  }


  register(payload: RegisterRequest): Observable<{ message: string }> {
    return this.http.post<{ message: string }>(`${this.api}/auth/register`, payload);
  }

  me(): Observable<MeResponse> {
    return this.http.get<MeResponse>(`${this.api}/auth/me`).pipe(
      tap(profile => this.tokenService.saveProfile(profile))
    );
  }


  refreshToken(): Observable<RefreshTokenResponse> {
    const payload: RefreshTokenRequest = {
      refreshToken: localStorage.getItem('refreshToken') || ''
    };

    return this.http.post<RefreshTokenResponse>(`${this.api}/auth/refresh`, payload).pipe(
      tap((res) => {
        localStorage.setItem('accessToken', res.accessToken);
        localStorage.setItem('refreshToken', res.refreshToken);
        if (res.roles?.length) {
          localStorage.setItem('roles', JSON.stringify(res.roles));
        }
      })
    );
  }


  verifyEmail(payload: VerificarCorreoRequest): Observable<{ message: string }> {
    return this.http.post<{ message: string }>(`${this.api}/auth/verificar-correo`, payload);
  }

  resendToken(payload: ReenviarTokenRequest): Observable<{ message: string }> {
    return this.http.post<{ message: string }>(`${this.api}/auth/reenviar-token`, payload);
  }


  requestPasswordReset(payload: SolicitarRecuperacionRequest): Observable<{ message: string }> {
    return this.http.post<{ message: string }>(`${this.api}/auth/solicitar-recuperacion`, payload);
  }

  resetPassword(payload: ResetPasswordRequest): Observable<{ message: string }> {
    return this.http.post<{ message: string }>(`${this.api}/auth/reset-password`, payload);
  }


  listUsers(): Observable<UsuarioAdminResponse[]> {
    return this.http.get<UsuarioAdminResponse[]>(`${this.api}/admin/usuarios`);
  }

  assignRole(idUsuario: number, payload: AsignarRolRequest): Observable<{ message: string }> {
    return this.http.post<{ message: string }>(
      `${this.api}/admin/usuarios/${idUsuario}/roles`,
      payload
    );
  }

  changeUserStatus(idUsuario: number, payload: CambiarEstadoUsuarioRequest): Observable<{ message: string }> {
    return this.http.put<{ message: string }>(
      `${this.api}/admin/usuarios/${idUsuario}/estado`,
      payload
    );
  }


  getAccessToken(): string | null {
    return localStorage.getItem('accessToken');
  }

  isAuthenticated(): boolean {
    return !!this.getAccessToken();
  }

  logout(): void {
    this.tokenService.clear();
    this.router.navigate(['/login']);
  }
}