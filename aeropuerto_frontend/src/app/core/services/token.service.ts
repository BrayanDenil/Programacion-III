import { Injectable, computed, signal } from '@angular/core';
import { AuthResponse, MeResponse } from '../models/auth.models';

@Injectable({ providedIn: 'root' })
export class TokenService {
  private _user = signal<MeResponse | null>(this.readUser());
  readonly user = computed(() => this._user());

  saveSession(response: AuthResponse): void {
    localStorage.setItem('accessToken', response.accessToken);
    localStorage.setItem('refreshToken', response.refreshToken);
    localStorage.setItem('roles', JSON.stringify(response.roles || []));
    localStorage.setItem('nombre', response.nombreCompleto || '');
  }

  saveProfile(profile: MeResponse): void {
    localStorage.setItem('profile', JSON.stringify(profile));
    this._user.set(profile);
  }

  clear(): void {
    localStorage.removeItem('accessToken');
    localStorage.removeItem('refreshToken');
    localStorage.removeItem('roles');
    localStorage.removeItem('profile');
    localStorage.removeItem('nombre');
    this._user.set(null);
  }

  getAccessToken(): string | null { return localStorage.getItem('accessToken'); }
  getRefreshToken(): string | null { return localStorage.getItem('refreshToken'); }
  getRoles(): string[] { return JSON.parse(localStorage.getItem('roles') || '[]'); }
  isLoggedIn(): boolean { return !!this.getAccessToken(); }
  hasRole(role: string): boolean { return this.getRoles().includes(role); }

  private readUser(): MeResponse | null {
    const raw = localStorage.getItem('profile');
    return raw ? JSON.parse(raw) as MeResponse : null;
  }
}
