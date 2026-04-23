import { Component, inject, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ActivatedRoute, RouterLink } from '@angular/router';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { AuthService } from '../../core/services/auth.service';

@Component({
  standalone: true,
  selector: 'app-reset-password',
  imports: [CommonModule, ReactiveFormsModule, RouterLink],
  template: `
    <div class="auth-page">
      <div class="auth-card">
        <h2>Nueva contraseña</h2>
        <form [formGroup]="form" (ngSubmit)="submit()">
          <div class="field"><label>Nueva contraseña</label><input type="password" formControlName="nuevaPassword"></div>
          <button type="submit">Guardar contraseña</button>
        </form>
        <p class="message ok" *ngIf="success">{{ success }}</p>
        <p class="message error" *ngIf="error">{{ error }}</p>
        <a routerLink="/login">Volver a login</a>
      </div>
    </div>
  `,
  styles: [`.auth-page{min-height:100vh;display:grid;place-items:center;background:#f4f7fb;padding:24px}.auth-card{width:100%;max-width:420px;background:#fff;border-radius:18px;padding:24px;box-shadow:0 8px 24px rgba(0,0,0,.08)}.field{display:flex;flex-direction:column;gap:6px;margin-bottom:14px}input,button{padding:12px;border-radius:10px;border:1px solid #d1d5db}button{background:#2563eb;color:#fff;border:none}.message{margin-top:14px}.error{color:#b91c1c}.ok{color:#166534}`]
})
export class ResetPasswordComponent implements OnInit {
  private route = inject(ActivatedRoute);
  private fb = inject(FormBuilder);
  private authService = inject(AuthService);

  token = '';
  success = '';
  error = '';

  form = this.fb.nonNullable.group({
    nuevaPassword: ['', Validators.required]
  });

  ngOnInit(): void {
    this.token = this.route.snapshot.queryParamMap.get('token') || '';
  }

  submit() {
    if (this.form.invalid || !this.token) return;
    this.success = '';
    this.error = '';

    this.authService.resetPassword({
      token: this.token,
      nuevaPassword: this.form.getRawValue().nuevaPassword
    }).subscribe({
      next: (res) => this.success = res.message,
      error: (e) => this.error = e?.error?.message || 'No se pudo actualizar la contraseña'
    });
  }
}