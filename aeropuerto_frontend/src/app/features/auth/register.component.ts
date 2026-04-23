import { Component, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { RouterLink } from '@angular/router';
import { AuthService } from '../../core/services/auth.service';

@Component({
  standalone: true,
  selector: 'app-register',
  imports: [CommonModule, ReactiveFormsModule, RouterLink],
  template: `
    <div class="auth-page">
      <div class="card auth-card">
        <h2 class="section-title">Crear cuenta</h2>
        <form [formGroup]="form" (ngSubmit)="submit()">
          <div class="grid grid-2">
            <div class="field"><label>Pasaporte</label><input formControlName="pasaporte"></div>
            <div class="field"><label>Nombre completo</label><input formControlName="nombreCompleto"></div>
            <div class="field"><label>Fecha nacimiento</label><input formControlName="fechaNacimiento" type="date"></div>
            <div class="field"><label>Nacionalidad</label><input formControlName="nacionalidad"></div>
            <div class="field"><label>Correo</label><input formControlName="email" type="email"></div>
            <div class="field"><label>Código área</label><input formControlName="codigoArea"></div>
            <div class="field"><label>Teléfono</label><input formControlName="telefono"></div>
            <div class="field"><label>Teléfono emergencia</label><input formControlName="telefonoEmergencia"></div>
          </div>
          <div class="field"><label>Dirección</label><textarea formControlName="direccion"></textarea></div>
          <div class="field"><label>Contraseña</label><input formControlName="password" type="password"></div>
          <button type="submit" [disabled]="loading">{{ loading ? 'Registrando...' : 'Registrarme' }}</button>
          <p class="error" *ngIf="error">{{ error }}</p>
          <p class="ok" *ngIf="success">{{ success }}</p>
        </form>
        <p class="muted">¿Ya tienes cuenta? <a routerLink="/login">Inicia sesión</a></p>
      </div>
    </div>
  `,
  styles: [`
    .auth-page{min-height:100vh;display:grid;place-items:center;background:#f4f7fb;padding:24px}
    .auth-card{width:100%;max-width:760px;background:#fff;border-radius:18px;padding:24px;box-shadow:0 8px 24px rgba(0,0,0,.08)}
    .grid{display:grid;grid-template-columns:1fr 1fr;gap:14px}
    .field{display:flex;flex-direction:column;gap:6px}
    input,textarea,button{padding:12px;border-radius:10px;border:1px solid #d1d5db}
    button{margin-top:14px;background:#2563eb;color:#fff;border:none;cursor:pointer}
    .error{color:#b91c1c}.ok{color:#166534}
  `]
})
export class RegisterComponent {
  private fb = inject(FormBuilder);
  private authService = inject(AuthService);

  loading = false;
  error = '';
  success = '';

  form = this.fb.nonNullable.group({
    pasaporte: ['', Validators.required],
    nombreCompleto: ['', Validators.required],
    fechaNacimiento: [''],
    nacionalidad: [''],
    email: ['', [Validators.required, Validators.email]],
    codigoArea: [''],
    telefono: [''],
    telefonoEmergencia: [''],
    direccion: [''],
    password: ['', Validators.required]
  });

  submit() {
    if (this.form.invalid) return;

    this.loading = true;
    this.error = '';
    this.success = '';

    this.authService.register(this.form.getRawValue()).subscribe({
      next: (res) => {
        this.success = res.message;
      },
      error: (e) => {
        this.error = e?.error?.message || 'No se pudo registrar';
        this.loading = false;
      },
      complete: () => {
        this.loading = false;
      }
    });
  }
}
