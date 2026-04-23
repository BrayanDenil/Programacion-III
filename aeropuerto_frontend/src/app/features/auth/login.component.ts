import { Component, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
import { AuthService } from '../../core/services/auth.service';

@Component({
  standalone: true,
  selector: 'app-login',
  imports: [CommonModule, ReactiveFormsModule, RouterLink],
  template: `
    <div class="auth-page">
      <div class="card auth-card">
        <h2 class="section-title">Iniciar sesión</h2>
        <form [formGroup]="form" (ngSubmit)="submit()">
          <div class="field"><label>Correo</label><input formControlName="email" type="email"></div>
          <div class="field"><label>Contraseña</label><input formControlName="password" type="password"></div>
          <div class="field">
            <label>Rol</label>
            <select formControlName="rol">
              <option value="Cliente">Cliente</option>
              <option value="AdministradorAerolinea">Administrador Aerolínea</option>
              <option value="AdministradorAbordaje">Administrador Abordaje</option>
              <option value="ConsultasAerolinea">Consultas Aerolínea</option>
              <option value="SuperAdmin">SuperAdmin</option>
            </select>
          </div>
          <button type="submit" [disabled]="loading">{{ loading ? 'Entrando...' : 'Entrar' }}</button>
          <p class="error" *ngIf="error">{{ error }}</p>
          <p class="ok" *ngIf="success">{{ success }}</p>
        </form>
        <p class="muted">¿No tienes cuenta? <a routerLink="/registro">Regístrate</a></p>
        <div class="links">
          <a routerLink="/reenviar-token">Reenviar verificación</a>
          <a routerLink="/forgot-password">Olvidé mi contraseña</a>
        </div>
      </div>
    </div>
  `,
  styles: [`
    .auth-page{min-height:100vh;display:grid;place-items:center;background:#f4f7fb;padding:24px}
    .auth-card{width:100%;max-width:420px;background:#fff;border-radius:18px;padding:24px;box-shadow:0 8px 24px rgba(0,0,0,.08)}
    .field{display:flex;flex-direction:column;gap:6px;margin-bottom:14px}
    input,select,button{padding:12px;border-radius:10px;border:1px solid #d1d5db}
    button{background:#2563eb;color:#fff;border:none;cursor:pointer}
    .links{display:flex;flex-direction:column;gap:8px;margin-top:16px}
    .error{color:#b91c1c}.ok{color:#166534}
  `]
})
export class LoginComponent {
  private fb = inject(FormBuilder);
  private authService = inject(AuthService);
  private router = inject(Router);

  loading = false;
  error = '';
  success = '';

  form = this.fb.nonNullable.group({
    email: ['', [Validators.required, Validators.email]],
    password: ['', Validators.required],
    rol: ['Cliente', Validators.required]
  });

  submit() {
    if (this.form.invalid) return;

    this.loading = true;
    this.error = '';
    this.success = '';

    this.authService.login(this.form.getRawValue()).subscribe({
      next: () => {
        this.success = 'Inicio de sesión correcto';
        this.router.navigate(['/dashboard']);
      },
      error: (e) => {
        this.error = e?.error?.message || 'No se pudo iniciar sesión';
        this.loading = false;
      },
      complete: () => {
        this.loading = false;
      }
    });
  }
}
