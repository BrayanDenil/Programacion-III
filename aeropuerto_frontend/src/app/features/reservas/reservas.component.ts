import { Component, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { ReservasService } from '../../core/services/reservas.service';
import { Boleto, Reserva } from '../../core/models/domain.models';
import { SeatMapComponent } from '../seat-map/seat-map.component';
import { SeatMapItem } from '../../core/services/seat-map.service';

@Component({
  standalone: true,
  selector: 'app-reservas',
  imports: [CommonModule, ReactiveFormsModule, SeatMapComponent],
  template: `
    <div class="container">
      <div class="grid grid-2">
        <div class="card">
          <h2 class="section-title">Crear reserva</h2>
          <form [formGroup]="reservaForm" (ngSubmit)="crearReserva()">
            <div class="field"><label>ID Vuelo</label><input type="number" formControlName="idVuelo"></div>
            <div class="field"><label>ID Asiento</label><input type="number" formControlName="idAsiento"></div>
            <div class="field"><label>Fecha salida</label><input type="datetime-local" formControlName="fechaSalida"></div>
            <button type="submit">Reservar</button>
          </form>
        </div>
        <div class="card">
          <h2 class="section-title">Crear boleto</h2>
          <form [formGroup]="boletoForm" (ngSubmit)="crearBoleto()">
            <div class="field"><label>ID Vuelo</label><input type="number" formControlName="idVuelo"></div>
            <div class="field"><label>ID Clase</label><input type="number" formControlName="idClaseTipo"></div>
            <div class="field"><label>Precio total</label><input type="number" formControlName="precioTotal"></div>
            <div class="field"><label>Tipo pasajero</label><select formControlName="tipoPasajero"><option>adulto</option><option>niño</option><option>recien_nacido</option></select></div>
            <div class="field"><label><input type="checkbox" formControlName="requiereSillaRuedas"> Requiere silla de ruedas</label></div>
            <button type="submit">Crear boleto</button>
          </form>
        </div>
      </div>

      <div class="card" style="margin-top:16px;">
        <h3>Mis reservas</h3>
        <div class="table-wrap"><table><thead><tr><th>ID</th><th>Vuelo</th><th>Asiento</th><th>Estado</th><th></th></tr></thead>
        <tbody><tr *ngFor="let r of reservas"><td>{{ r.id }}</td><td>{{ r.idVuelo }}</td><td>{{ r.idAsiento }}</td><td>{{ r.estado }}</td><td><button (click)="confirmar(r.id)">Confirmar a boleto</button></td></tr></tbody></table></div>
      </div>

      <div class="card" style="margin-top:16px;">
        <h3>Mis boletos</h3>
        <div class="table-wrap">
          <table>
            <thead><tr><th>ID</th><th>Vuelo</th><th>Estado</th><th>Clase</th><th></th></tr></thead>
            <tbody>
              <tr *ngFor="let b of boletos">
                <td>{{ b.id }}</td>
                <td>{{ b.idVuelo }}</td>
                <td>{{ b.estado }}</td>
                <td>{{ b.idClaseTipo }}</td>
                <td class="actions">
                  <button class="secondary" (click)="seleccionarBoleto(b)">Elegir asiento</button>
                  <button class="secondary" (click)="asignarAutomatico(b.id)">Asiento automático</button>
                </td>
              </tr>
            </tbody>
          </table>
        </div>
      </div>

      <div class="card" style="margin-top:16px;" *ngIf="boletoSeleccionado">
        <h3>Mapa de asientos del boleto {{ boletoSeleccionado.id }}</h3>
        <app-seat-map
          [idVuelo]="boletoSeleccionado.idVuelo"
          [idClaseTipo]="boletoSeleccionado.idClaseTipo"
          [soloClase]="true"
          (seatSelected)="onSeatSelected($event)">
        </app-seat-map>

        <div style="margin-top:16px; display:flex; gap:12px; flex-wrap:wrap;">
          <button (click)="confirmarAsientoManual()" [disabled]="!selectedSeat">Confirmar asiento manual</button>
          <button class="secondary" (click)="cerrarSeleccion()">Cerrar</button>
        </div>

        <p class="muted" *ngIf="selectedSeat" style="margin-top:12px;">
          Seleccionado: {{ selectedSeat.codigo }} - {{ selectedSeat.clase }} - {{ selectedSeat.tipoUbicacion }}
        </p>
      </div>

      <p class="error" *ngIf="message">{{ message }}</p>
    </div>
  `
})
export class ReservasComponent {
  private service = inject(ReservasService);
  private fb = inject(FormBuilder);
  reservas: Reserva[] = [];
  boletos: Boleto[] = [];
  boletoSeleccionado: Boleto | null = null;
  selectedSeat: SeatMapItem | null = null;
  message = '';

  reservaForm = this.fb.nonNullable.group({
    idVuelo: [1, Validators.required],
    idAsiento: [1, Validators.required],
    fechaSalida: ['', Validators.required]
  });

  boletoForm = this.fb.nonNullable.group({
    idVuelo: [1, Validators.required],
    idClaseTipo: [1, Validators.required],
    precioTotal: [100, Validators.required],
    tipoPasajero: ['adulto', Validators.required],
    requiereSillaRuedas: [false],
    requiereAsistenciaEspecial: [false],
    observacionesAsistencia: ['']
  });

  constructor() { this.load(); }

  load() {
    this.service.listarReservas().subscribe(v => this.reservas = v);
    this.service.listarBoletos().subscribe(v => this.boletos = v);
  }

  crearReserva() {
    this.service.crearReserva(this.reservaForm.getRawValue()).subscribe({
      next: _ => { this.message = 'Reserva creada'; this.load(); },
      error: e => this.message = e?.error?.message || 'Error'
    });
  }

  crearBoleto() {
    this.service.crearBoleto(this.boletoForm.getRawValue()).subscribe({
      next: _ => { this.message = 'Boleto creado'; this.load(); },
      error: e => this.message = e?.error?.message || 'Error'
    });
  }

  confirmar(idReserva: number) {
    this.service.confirmarReserva(idReserva, {
      idClaseTipo: 1,
      precioTotal: 100,
      tipoPasajero: 'adulto',
      requiereSillaRuedas: false,
      requiereAsistenciaEspecial: false,
      observacionesAsistencia: ''
    }).subscribe({
      next: _ => { this.message = 'Reserva confirmada'; this.load(); },
      error: e => this.message = e?.error?.message || 'Error'
    });
  }

  asignarAutomatico(idBoleto: number) {
    this.service.asignarAsientoAutomatico(idBoleto).subscribe({
      next: _ => { this.message = 'Asiento automático asignado'; this.load(); },
      error: e => this.message = e?.error?.message || 'Error'
    });
  }

  seleccionarBoleto(boleto: Boleto) {
    this.boletoSeleccionado = boleto;
    this.selectedSeat = null;
    this.message = '';
  }

  onSeatSelected(seat: SeatMapItem) {
    this.selectedSeat = seat;
  }

  confirmarAsientoManual() {
    if (!this.boletoSeleccionado || !this.selectedSeat) {
      this.message = 'Debes seleccionar un asiento';
      return;
    }

    this.service.asignarAsiento(this.boletoSeleccionado.id, {
      idAsiento: this.selectedSeat.idAsiento,
      idVuelo: this.boletoSeleccionado.idVuelo,
      idSegmento: null,
      fila: this.selectedSeat.fila,
      columna: this.selectedSeat.columna
    }).subscribe({
      next: _ => {
        this.message = 'Asiento asignado correctamente';
        this.boletoSeleccionado = null;
        this.selectedSeat = null;
        this.load();
      },
      error: e => this.message = e?.error?.message || 'No se pudo asignar el asiento'
    });
  }

  cerrarSeleccion() {
    this.boletoSeleccionado = null;
    this.selectedSeat = null;
  }
}
