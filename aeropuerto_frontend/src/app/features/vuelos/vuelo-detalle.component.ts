import { Component, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ActivatedRoute } from '@angular/router';
import { VuelosService } from '../../core/services/vuelos.service';
import { Segmento, Tarifa, Vuelo } from '../../core/models/domain.models';
import { SeatMapComponent } from '../seat-map/seat-map.component';

@Component({
  standalone: true,
  selector: 'app-vuelo-detalle',
  imports: [CommonModule, SeatMapComponent],
  template: `
    <div class="container" *ngIf="vuelo">
      <div class="card">
        <h2 class="section-title">Vuelo {{ vuelo.numeroVuelo }}</h2>
        <p><strong>Estado:</strong> {{ vuelo.estado }}</p>
        <p><strong>Salida:</strong> {{ vuelo.fechaSalida | date:'medium' }}</p>
        <p><strong>Llegada:</strong> {{ vuelo.fechaLlegada | date:'medium' }}</p>
      </div>

      <div class="grid grid-2" style="margin-top:16px;">
        <div class="card">
          <h3>Tarifas</h3>
          <ul>
            <li *ngFor="let tarifa of tarifas">
              {{ tarifa.claseTipo?.nombre || 'Clase' }} - {{ tarifa.precio | currency:'USD' }}
            </li>
          </ul>
        </div>
        <div class="card">
          <h3>Segmentos</h3>
          <ul>
            <li *ngFor="let seg of segmentos">
              Segmento {{ seg.numeroSegmento }} - {{ seg.fechaSalida | date:'short' }}
            </li>
          </ul>
        </div>
      </div>

      <div class="card" style="margin-top:16px;">
        <h3>Mapa de asientos visual</h3>
        <app-seat-map [idVuelo]="vuelo.id"></app-seat-map>
      </div>
    </div>
  `
})
export class VueloDetalleComponent {
  private route = inject(ActivatedRoute);
  private service = inject(VuelosService);

  vuelo?: Vuelo;
  tarifas: Tarifa[] = [];
  segmentos: Segmento[] = [];

  constructor() {
    const id = Number(this.route.snapshot.paramMap.get('id'));
    this.service.obtenerVuelo(id).subscribe(v => this.vuelo = v);
    this.service.obtenerTarifas(id).subscribe(v => this.tarifas = v);
    this.service.obtenerSegmentos(id).subscribe(v => this.segmentos = v);
  }
}
