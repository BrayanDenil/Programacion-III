import { Component, inject, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { VuelosService } from '../../core/services/vuelos.service';
import { AuthService } from '../../core/services/auth.service';

@Component({
  standalone: true,
  selector: 'app-admin-panel',
  imports: [CommonModule, ReactiveFormsModule],
  template: `
    <div class="container">
      <div class="grid grid-2">
        <div class="card">
          <h2 class="section-title">Crear aerolínea</h2>
          <form [formGroup]="aerolineaForm" (ngSubmit)="crearAerolinea()">
            <div class="field"><label>Nombre</label><input formControlName="nombre"></div>
            <button type="submit">Crear</button>
          </form>
        </div>

        <div class="card">
          <h2 class="section-title">Crear aeropuerto</h2>
          <form [formGroup]="aeropuertoForm" (ngSubmit)="crearAeropuerto()">
            <div class="field"><label>Nombre</label><input formControlName="nombre"></div>
            <div class="field"><label>Ciudad</label><input formControlName="ciudad"></div>
            <div class="field"><label>País</label><input formControlName="pais"></div>
            <button type="submit">Crear</button>
          </form>
        </div>

        <div class="card">
          <h2 class="section-title">Crear avión</h2>
          <form [formGroup]="avionForm" (ngSubmit)="crearAvion()">
            <div class="field"><label>Modelo</label><input formControlName="modelo"></div>
            <div class="field"><label>Capacidad total</label><input type="number" formControlName="capacidadTotal"></div>
            <div class="field"><label>Total filas</label><input type="number" formControlName="totalFilas"></div>
            <div class="field"><label>Total columnas</label><input type="number" formControlName="totalColumnas"></div>
            <div class="field"><label>ID Aerolínea</label><input type="number" formControlName="idAerolinea"></div>
            <button type="submit">Crear</button>
          </form>
        </div>

        <div class="card">
          <h2 class="section-title">Crear vuelo</h2>
          <form [formGroup]="vueloForm" (ngSubmit)="crearVuelo()">
            <div class="field"><label>Número vuelo</label><input formControlName="numeroVuelo"></div>
            <div class="field"><label>Fecha salida</label><input type="datetime-local" formControlName="fechaSalida"></div>
            <div class="field"><label>Fecha llegada</label><input type="datetime-local" formControlName="fechaLlegada"></div>
            <div class="field"><label>ID Avión</label><input type="number" formControlName="idAvion"></div>
            <div class="field"><label>ID Aerolínea</label><input type="number" formControlName="idAerolinea"></div>
            <div class="field"><label>ID Aeropuerto origen</label><input type="number" formControlName="idAeropuertoOrigen"></div>
            <div class="field"><label>ID Aeropuerto destino</label><input type="number" formControlName="idAeropuertoDestino"></div>
            <div class="field"><label><input type="checkbox" formControlName="equipaje"> Permite equipaje</label></div>
            <button type="submit">Crear</button>
          </form>
        </div>
      </div>

      <div class="card" style="margin-top: 24px;">
        <h2 class="section-title">Usuarios registrados</h2>

        <button type="button" (click)="cargarUsuarios()">Actualizar lista</button>

        <table *ngIf="usuarios.length > 0" style="width:100%; margin-top:16px; border-collapse:collapse;">
          <thead>
            <tr>
              <th style="text-align:left; padding:8px; border-bottom:1px solid #ddd;">ID</th>
              <th style="text-align:left; padding:8px; border-bottom:1px solid #ddd;">Nombre</th>
              <th style="text-align:left; padding:8px; border-bottom:1px solid #ddd;">Email</th>
              <th style="text-align:left; padding:8px; border-bottom:1px solid #ddd;">Rol</th>
              <th style="text-align:left; padding:8px; border-bottom:1px solid #ddd;">Estado</th>
            </tr>
          </thead>
          <tbody>
            <tr *ngFor="let u of usuarios">
              <td style="padding:8px; border-bottom:1px solid #eee;">{{ u.id }}</td>
              <td style="padding:8px; border-bottom:1px solid #eee;">{{ u.nombre }}</td>
              <td style="padding:8px; border-bottom:1px solid #eee;">{{ u.email }}</td>
              <td style="padding:8px; border-bottom:1px solid #eee;">{{ u.roles?.join(', ') || '-' }}</td>
              <td style="padding:8px; border-bottom:1px solid #eee;">
                {{ u.estado ? 'Activo' : 'Inactivo' }}
              </td>
            </tr>
          </tbody>
        </table>

        <p *ngIf="usuarios.length === 0" style="margin-top:16px;">
          No hay usuarios para mostrar.
        </p>
      </div>

      <p class="badge success" *ngIf="message">{{ message }}</p>
    </div>
  `
})
export class AdminPanelComponent implements OnInit {
  private fb = inject(FormBuilder);
  private vuelos = inject(VuelosService);
  private authService = inject(AuthService);

  message = '';
  usuarios: any[] = [];

  aerolineaForm = this.fb.nonNullable.group({
    nombre: ['', Validators.required]
  });

  aeropuertoForm = this.fb.nonNullable.group({
    nombre: ['', Validators.required],
    ciudad: ['', Validators.required],
    pais: ['', Validators.required]
  });

  avionForm = this.fb.nonNullable.group({
    modelo: ['', Validators.required],
    capacidadTotal: [180, Validators.required],
    totalFilas: [30, Validators.required],
    totalColumnas: [6, Validators.required],
    idAerolinea: [1, Validators.required]
  });

  vueloForm = this.fb.nonNullable.group({
    numeroVuelo: ['', Validators.required],
    fechaSalida: ['', Validators.required],
    fechaLlegada: ['', Validators.required],
    idAvion: [1, Validators.required],
    idAerolinea: [1, Validators.required],
    idAeropuertoOrigen: [1, Validators.required],
    idAeropuertoDestino: [2, Validators.required],
    equipaje: [true]
  });

  ngOnInit(): void {
    this.cargarUsuarios();
  }

  crearAerolinea() {
    this.vuelos.crearAerolinea(this.aerolineaForm.getRawValue())
      .subscribe({
        next: () => this.message = 'Aerolínea creada',
        error: () => this.message = 'Error al crear aerolínea'
      });
  }

  crearAeropuerto() {
    this.vuelos.crearAeropuerto(this.aeropuertoForm.getRawValue())
      .subscribe({
        next: () => this.message = 'Aeropuerto creado',
        error: () => this.message = 'Error al crear aeropuerto'
      });
  }

  crearAvion() {
    this.vuelos.crearAvion(this.avionForm.getRawValue())
      .subscribe({
        next: () => this.message = 'Avión creado',
        error: () => this.message = 'Error al crear avión'
      });
  }

  crearVuelo() {
    this.vuelos.crearVuelo(this.vueloForm.getRawValue())
      .subscribe({
        next: () => this.message = 'Vuelo creado',
        error: () => this.message = 'Error al crear vuelo'
      });
  }

  cargarUsuarios() {
    this.authService.listUsers()
      .subscribe({
        next: (res) => this.usuarios = res,
        error: () => {
          this.message = 'No se pudieron cargar los usuarios';
          this.usuarios = [];
        }
      });
  }
}