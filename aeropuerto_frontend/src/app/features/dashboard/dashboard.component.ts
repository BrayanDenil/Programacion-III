import { Component, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';
import { TokenService } from '../../core/services/token.service';

@Component({
  standalone: true,
  selector: 'app-dashboard',
  imports: [CommonModule, RouterLink],
  template: `
    <div class="container">
      <div class="card">
        <h2 class="section-title">Bienvenido Aeropueto Los Primos, {{ tokenService.user()?.nombre }}</h2>
        <p class="muted">Rol(es): {{ tokenService.getRoles().join(', ') }}</p>
      </div>
      <div class="grid grid-3" style="margin-top:16px;">
        <a class="card" routerLink="/vuelos"><h3>Vuelos</h3><p class="muted">Consulta vuelos, segmentos y tarifas.</p></a>
        <a class="card" routerLink="/reservas"><h3>Reservas</h3><p class="muted">Gestiona reservas, boletos y asientos.</p></a>
        <a class="card" routerLink="/pagos"><h3>Pagos</h3><p class="muted">Consulta y registra pagos por boleto.</p></a>
      </div>
    </div>
  `
})
export class DashboardComponent { tokenService = inject(TokenService); }
