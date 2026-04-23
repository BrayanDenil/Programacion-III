import { Component, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';
import { VuelosService } from '../../core/services/vuelos.service';
import { Vuelo } from '../../core/models/domain.models';

@Component({
  standalone: true,
  selector: 'app-vuelos',
  imports: [CommonModule, RouterLink],
  template: `
    <div class="container">
      <div class="card">
        <h2 class="section-title">Vuelos disponibles</h2>
        <div class="table-wrap">
          <table>
            <thead><tr><th>ID</th><th>Número</th><th>Salida</th><th>Estado</th><th></th></tr></thead>
            <tbody>
              <tr *ngFor="let vuelo of vuelos">
                <td>{{ vuelo.id }}</td>
                <td>{{ vuelo.numeroVuelo }}</td>
                <td>{{ vuelo.fechaSalida | date:'short' }}</td>
                <td><span class="badge">{{ vuelo.estado }}</span></td>
                <td><a class="nav-link" [routerLink]="['/vuelos', vuelo.id]">Ver detalle</a></td>
              </tr>
            </tbody>
          </table>
        </div>
      </div>
    </div>
  `
})
export class VuelosComponent {
  private service = inject(VuelosService);
  vuelos: Vuelo[] = [];
  constructor() { this.service.listarVuelos().subscribe(v => this.vuelos = v); }
}
