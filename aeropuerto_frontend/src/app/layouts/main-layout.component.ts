import { Component, inject } from '@angular/core';
import { Router, RouterLink, RouterOutlet } from '@angular/router';
import { CommonModule } from '@angular/common';
import { TokenService } from '../core/services/token.service';
import { AuthService } from '../core/services/auth.service';

@Component({
  standalone: true,
  selector: 'app-main-layout',
  imports: [CommonModule, RouterOutlet, RouterLink],
  template: `
    <nav class="navbar">
      <div><strong>Aeropuerto</strong></div>

      <div class="nav-links">
        <a class="nav-link" routerLink="/dashboard">Dashboard</a>
        <a class="nav-link" routerLink="/vuelos">Vuelos</a>
        <a class="nav-link" routerLink="/reservas">Reservas</a>
        <a class="nav-link" routerLink="/pagos">Pagos</a>

        <!-- REPORTES -->
        <a
          class="nav-link"
          *ngIf="hasAny(['SuperAdmin','ConsultasAerolinea'])"
          routerLink="/reportes">
          Reportes
        </a>

        <!-- ADMIN USUARIOS -->
        <a
          class="nav-link"
          *ngIf="hasAny(['SuperAdmin'])"
          routerLink="/admin/usuarios">
          Admin usuarios
        </a>

        <!-- PANEL ADMIN (LO QUE TE FALTABA) -->
        <a
          class="nav-link"
          *ngIf="hasAny(['SuperAdmin'])"
          routerLink="/admin/panel">
          Panel Admin
        </a>
      </div>

      <div class="actions">
        <span>{{ tokenService.user()?.nombre || 'Usuario' }}</span>
        <button class="secondary" (click)="logout()">Salir</button>
      </div>
    </nav>

    <router-outlet></router-outlet>
  `
})
export class MainLayoutComponent {
  tokenService = inject(TokenService);
  private authService = inject(AuthService);
  private router = inject(Router);

  hasAny(roles: string[]) {
    return roles.some(r => this.tokenService.hasRole(r));
  }

  logout() {
    this.authService.logout();
    this.router.navigate(['/']);
  }
}