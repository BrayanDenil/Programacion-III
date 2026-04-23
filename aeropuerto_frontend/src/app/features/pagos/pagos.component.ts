import { Component, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { PagosService } from '../../core/services/pagos.service';
import { EquipajeService } from '../../core/services/equipaje.service';
import { Pago, Maleta } from '../../core/models/domain.models';

@Component({
  standalone: true,
  selector: 'app-pagos',
  imports: [CommonModule, ReactiveFormsModule],
  template: `
    <div class="container">
      <div class="grid grid-2">
        <div class="card">
          <h2 class="section-title">Registrar pago</h2>
          <form [formGroup]="pagoForm" (ngSubmit)="crearPago()">
            <div class="field"><label>ID Boleto</label><input type="number" formControlName="idBoleto"></div>
            <div class="field"><label>Monto</label><input type="number" formControlName="monto"></div>
            <div class="field"><label>Método</label><select formControlName="metodo"><option>tarjeta</option><option>efectivo</option><option>transferencia</option></select></div>
            <button type="submit">Crear pago</button>
          </form>
          <div class="actions" style="margin-top:12px;"><button class="secondary" (click)="cargarPagos()">Consultar pagos</button></div>
        </div>
        <div class="card">
          <h2 class="section-title">Registrar equipaje</h2>
          <form [formGroup]="maletaForm" (ngSubmit)="crearMaleta()">
            <div class="field"><label>ID Boleto</label><input type="number" formControlName="idBoleto"></div>
            <div class="field"><label>Peso</label><input type="number" formControlName="peso"></div>
            <div class="field"><label><input type="checkbox" formControlName="esExtra"> Es equipaje extra</label></div>
            <button type="submit">Agregar maleta</button>
          </form>
          <div class="actions" style="margin-top:12px;"><button class="secondary" (click)="cargarMaletas()">Consultar maletas</button></div>
        </div>
      </div>

      <div class="card" style="margin-top:16px;">
        <h3>Pagos del boleto</h3>
        <div class="table-wrap"><table><thead><tr><th>ID</th><th>Monto</th><th>Método</th><th>Estado</th><th></th></tr></thead>
        <tbody><tr *ngFor="let p of pagos"><td>{{ p.id }}</td><td>{{ p.monto }}</td><td>{{ p.metodo }}</td><td>{{ p.estado }}</td><td class="actions"><button (click)="confirmar(p.id)">Confirmar</button><button class="danger" (click)="rechazar(p.id)">Rechazar</button></td></tr></tbody></table></div>
      </div>

      <div class="card" style="margin-top:16px;">
        <h3>Equipaje del boleto</h3>
        <div class="table-wrap"><table><thead><tr><th>ID</th><th>Peso</th><th>Extra</th><th>Costo</th></tr></thead>
        <tbody><tr *ngFor="let m of maletas"><td>{{ m.id }}</td><td>{{ m.peso }}</td><td>{{ m.esExtra }}</td><td>{{ m.costoExtra }}</td></tr></tbody></table></div>
      </div>
      <p class="error" *ngIf="message">{{ message }}</p>
    </div>
  `
})
export class PagosComponent {
  private pagosService = inject(PagosService);
  private equipajeService = inject(EquipajeService);
  private fb = inject(FormBuilder);
  pagos: Pago[] = [];
  maletas: Maleta[] = [];
  message = '';

  pagoForm = this.fb.nonNullable.group({ idBoleto: [1, Validators.required], monto: [100, Validators.required], metodo: ['tarjeta', Validators.required] });
  maletaForm = this.fb.nonNullable.group({ idBoleto: [1, Validators.required], peso: [10, Validators.required], esExtra: [false, Validators.required] });

  cargarPagos() { const id = this.pagoForm.getRawValue().idBoleto; this.pagosService.listarPorBoleto(id).subscribe(v => this.pagos = v); }
  cargarMaletas() { const id = this.maletaForm.getRawValue().idBoleto; this.equipajeService.listarPorBoleto(id).subscribe(v => this.maletas = v); }
  crearPago() { this.pagosService.crearPago(this.pagoForm.getRawValue()).subscribe({ next: _ => this.cargarPagos(), error: e => this.message = e?.error?.message || 'Error' }); }
  confirmar(id: number) { this.pagosService.confirmarPago(id).subscribe({ next: _ => this.cargarPagos(), error: e => this.message = e?.error?.message || 'Error' }); }
  rechazar(id: number) { this.pagosService.rechazarPago(id).subscribe({ next: _ => this.cargarPagos(), error: e => this.message = e?.error?.message || 'Error' }); }
  crearMaleta() { this.equipajeService.crearMaleta(this.maletaForm.getRawValue()).subscribe({ next: _ => this.cargarMaletas(), error: e => this.message = e?.error?.message || 'Error' }); }
}
