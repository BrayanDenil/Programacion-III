import { Component, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { AuthService } from '../../core/services/auth.service';

@Component({
  standalone: true,
  selector: 'app-forgot-password',
  imports: [CommonModule, ReactiveFormsModule],
  template: `
    <div class="auth-page">
      <div class="auth-card">
        <h2>Recuperar contraseña</h2>
        <form [formGroup]="form" (ngSubmit)="submit()">
          <div class="field"><label>Correo</label><input type="email" formControlName="email"></div>
          <button type="submit">Enviar correo</button>
        </form>
        <p class="message ok" *ngIf="success">{{ success }}</p>
        <p class="message error" *ngIf="error">{{ error }}</p>
      </div>
    </div>
  `,
  styles: [`.auth-page{min-height:100vh;display:grid;place-items:center;background:#f4f7fb;padding:24px}.auth-card{width:100%;max-width:420px;background:#fff;border-radius:18px;padding:24px;box-shadow:0 8px 24px rgba(0,0,0,.08)}.field{display:flex;flex-direction:column;gap:6px;margin-bottom:14px}input,button{padding:12px;border-radius:10px;border:1px solid #d1d5db}button{background:#2563eb;color:#fff;border:none}.message{margin-top:14px}.error{color:#b91c1c}.ok{color:#166534}`]
})
export class ForgotPasswordComponent {
  private fb = inject(FormBuilder);
  private authService = inject(AuthService);

  success = '';
  error = '';

  form = this.fb.nonNullable.group({
    email: ['', [Validators.required, Validators.email]]
  });

  submit() {
    if (this.form.invalid) return;
    this.success = '';
    this.error = '';

    this.authService.requestPasswordReset(this.form.getRawValue()).subscribe({
      next: (res) => this.success = res.message,
      error: (e) => this.error = e?.error?.message || 'No se pudo enviar el correo'
    });
  }
}