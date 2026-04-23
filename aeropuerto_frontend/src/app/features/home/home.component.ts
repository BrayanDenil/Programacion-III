import { Component } from '@angular/core';
import { RouterLink } from '@angular/router';

@Component({
  standalone: true,
  selector: 'app-home',
  imports: [RouterLink],
  template: `
    <div class="navbar">
      <div><strong>Aeropuerto Los Primos</strong></div>
      <div class="nav-links">
        <a class="nav-link" routerLink="/login">Iniciar sesión</a>
        <a class="nav-link" routerLink="/registro">Registrarse</a>
      </div>
    </div>
    <div class="container hero">
      <h1>Sistema de Aerolínea</h1>
      <p>vuelos, reservas, pagos, equipaje, abordaje y reportes.</p>
      <div class="grid grid-3">
        <div class="card"><h3>Consulta vuelos</h3><p class="muted">Explora vuelos, tarifas, segmentos y mapa de asientos.</p></div>
        <div class="card"><h3>Reserva y compra</h3><p class="muted">Crea reservas, confirma boletos y registra pagos.</p></div>
        <div class="card"><h3>Administración</h3><p class="muted">Gestiona vuelos y consulta reportes en PDF.</p></div>
      </div>
    </div>
  `
})
export class HomeComponent {}
