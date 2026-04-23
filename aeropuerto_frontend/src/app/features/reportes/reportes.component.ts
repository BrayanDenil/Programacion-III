import { Component, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { ReportesService } from '../../core/services/reportes.service';
import { ReporteGeneral } from '../../core/models/domain.models';

@Component({
  standalone: true,
  selector: 'app-reportes',
  imports: [CommonModule, ReactiveFormsModule],
  template: `
    <div class="container">
      <div class="card">
        <h2 class="section-title">Reportes por vuelo</h2>
        <form [formGroup]="form" (ngSubmit)="consultar()" class="grid grid-2">
          <div class="field"><label>ID Vuelo</label><input type="number" formControlName="idVuelo"></div>
          <div class="actions" style="align-items:end;"><button type="submit">Consultar</button></div>
        </form>
      </div>
      <div *ngIf="reporte" class="grid grid-2" style="margin-top:16px;">
        <div class="card"><h3>Ingresos</h3><p>Total boletos: {{ reporte.ingresos.totalBoletos }}</p><p>Total ingresos: {{ reporte.ingresos.totalIngresos }}</p></div>
        <div class="card"><h3>Abordaje</h3><p>Abordados: {{ reporte.abordaje.abordados }}</p><p>No abordados: {{ reporte.abordaje.noAbordados }}</p></div>
        <div class="card"><h3>Equipaje</h3><p>Total maletas: {{ reporte.equipaje.totalMaletas }}</p><p>Peso total: {{ reporte.equipaje.pesoTotal }}</p></div>
        <div class="card"><h3>Ocupación</h3><p>Total boletos: {{ reporte.ocupacion.totalBoletos }}</p><p>Abordados: {{ reporte.ocupacion.abordados }}</p></div>
      </div>
      <div class="card" style="margin-top:16px;" *ngIf="reporte">
        <h3>Descargas PDF</h3>
        <div class="actions">
          <button (click)="descargar('general')">General PDF</button>
          <button (click)="descargar('ingresos')">Ingresos PDF</button>
          <button (click)="descargar('abordaje')">Abordaje PDF</button>
          <button (click)="descargar('equipaje')">Equipaje PDF</button>
        </div>
      </div>
    </div>
  `
})
export class ReportesComponent {
  private service = inject(ReportesService);
  private fb = inject(FormBuilder);
  reporte?: ReporteGeneral;
  form = this.fb.nonNullable.group({ idVuelo: [1, Validators.required] });

  consultar() { this.service.general(this.form.getRawValue().idVuelo).subscribe(v => this.reporte = v); }
  descargar(tipo: 'general'|'ingresos'|'abordaje'|'equipaje') {
    const id = this.form.getRawValue().idVuelo;
    const obs = tipo === 'general' ? this.service.descargarGeneralPdf(id)
      : tipo === 'ingresos' ? this.service.descargarIngresosPdf(id)
      : tipo === 'abordaje' ? this.service.descargarAbordajePdf(id)
      : this.service.descargarEquipajePdf(id);
    obs.subscribe(blob => {
      const url = URL.createObjectURL(blob);
      const a = document.createElement('a');
      a.href = url;
      a.download = `reporte_${tipo}_vuelo_${id}.pdf`;
      a.click();
      URL.revokeObjectURL(url);
    });
  }
}
