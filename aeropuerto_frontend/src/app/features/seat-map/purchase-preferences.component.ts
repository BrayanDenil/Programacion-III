import { Component, EventEmitter, Output } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

@Component({
  standalone: true,
  selector: 'app-purchase-preferences',
  imports: [CommonModule, FormsModule],
  template: `
    <div class="card">
      <h3>Preferencias de asiento</h3>

      <div class="field">
        <label>Preferencia</label>
        <select [(ngModel)]="preferencia">
          <option value="">Sin preferencia</option>
          <option value="ventana">Ventana</option>
          <option value="pasillo">Pasillo</option>
          <option value="centro">Centro</option>
        </select>
      </div>

      <div class="field">
        <label>Tipo de pasajero</label>
        <select [(ngModel)]="tipoPasajero">
          <option value="adulto">Adulto</option>
          <option value="niño">Niño</option>
          <option value="recien_nacido">Recién nacido</option>
        </select>
      </div>

      <div class="field">
        <label><input type="checkbox" [(ngModel)]="requiereSillaRuedas"> Requiere silla de ruedas</label>
      </div>

      <button (click)="emitir()">Usar en asignación automática</button>
    </div>
  `
})
export class PurchasePreferencesComponent {
  preferencia = '';
  tipoPasajero = 'adulto';
  requiereSillaRuedas = false;

  @Output() apply = new EventEmitter<any>();

  emitir(): void {
    this.apply.emit({
      preferencia: this.preferencia || null,
      tipoPasajero: this.tipoPasajero,
      requiereSillaRuedas: this.requiereSillaRuedas
    });
  }
}
