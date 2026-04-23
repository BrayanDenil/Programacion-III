import { Component, inject, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ActivatedRoute, RouterLink } from '@angular/router';
import { AuthService } from '../../core/services/auth.service';

@Component({
  standalone: true,
  selector: 'app-verify-email',
  imports: [CommonModule, RouterLink],
  template: `
    <div class="auth-page">
      <div class="auth-card">
        <h2>Verificación de cuenta</h2>
        <p>{{ message }}</p>
        <a routerLink="/login">Ir a iniciar sesión</a>
      </div>
    </div>
  `,
  styles: [`.auth-page{min-height:100vh;display:grid;place-items:center;background:#f4f7fb;padding:24px}.auth-card{width:100%;max-width:480px;background:#fff;border-radius:18px;padding:24px;box-shadow:0 8px 24px rgba(0,0,0,.08)}`]
})
export class VerifyEmailComponent implements OnInit {
  private route = inject(ActivatedRoute);
  private authService = inject(AuthService);

  message = 'Verificando...';

  ngOnInit(): void {
    const token = this.route.snapshot.queryParamMap.get('token');
    if (!token) {
      this.message = 'Token inválido';
      return;
    }

    this.authService.verifyEmail({ token }).subscribe({
      next: (res) => this.message = res.message,
      error: (e) => this.message = e?.error?.message || 'No se pudo verificar la cuenta'
    });
  }
}