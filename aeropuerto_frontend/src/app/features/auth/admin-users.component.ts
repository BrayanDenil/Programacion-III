import { Component, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { AuthService } from '../../core/services/auth.service';

@Component({
  standalone: true,
  selector: 'app-admin-users',
  imports: [CommonModule, ReactiveFormsModule],
  template: `
    <div class="container">
      <div class="card">
        <h2>Administración de usuarios</h2>

        <form [formGroup]="rolForm" (ngSubmit)="asignarRol()">
          <h3>Asignar rol</h3>
          <div class="field"><label>ID Usuario</label><input type="number" formControlName="idUsuario"></div>
          <div class="field"><label>Rol</label><input formControlName="rol"></div>
          <button type="submit">Asignar</button>
        </form>

        <hr>

        <form [formGroup]="estadoForm" (ngSubmit)="cambiarEstado()">
          <h3>Cambiar estado</h3>
          <div class="field"><label>ID Usuario</label><input type="number" formControlName="idUsuario"></div>
          <div class="field"><label><input type="checkbox" formControlName="estado"> Activo</label></div>
          <button type="submit">Guardar</button>
        </form>

        <p class="message ok" *ngIf="success">{{ success }}</p>
        <p class="message error" *ngIf="error">{{ error }}</p>
      </div>
    </div>
  `,
  styles: [`.container{padding:24px}.card{max-width:640px;background:#fff;border-radius:18px;padding:24px;box-shadow:0 8px 24px rgba(0,0,0,.08)}.field{display:flex;flex-direction:column;gap:6px;margin-bottom:14px}input,button{padding:12px;border-radius:10px;border:1px solid #d1d5db}button{background:#2563eb;color:#fff;border:none}.message{margin-top:14px}.error{color:#b91c1c}.ok{color:#166534}`]
})
export class AdminUsersComponent {
  private fb = inject(FormBuilder);
  private authService = inject(AuthService);

  success = '';
  error = '';

  rolForm = this.fb.nonNullable.group({
    idUsuario: [0, Validators.required],
    rol: ['', Validators.required]
  });

  estadoForm = this.fb.nonNullable.group({
    idUsuario: [0, Validators.required],
    estado: [true, Validators.required]
  });

  asignarRol() {
    if (this.rolForm.invalid) return;
    this.success = '';
    this.error = '';

    const value = this.rolForm.getRawValue();
    this.authService.assignRole(value.idUsuario, { rol: value.rol }).subscribe({
      next: (res) => this.success = res.message,
      error: (e) => this.error = e?.error?.message || 'No se pudo asignar el rol'
    });
  }

  cambiarEstado() {
    if (this.estadoForm.invalid) return;
    this.success = '';
    this.error = '';

    const value = this.estadoForm.getRawValue();
    this.authService.changeUserStatus(value.idUsuario, { estado: value.estado }).subscribe({
      next: (res) => this.success = res.message,
      error: (e) => this.error = e?.error?.message || 'No se pudo cambiar el estado'
    });
  }
}
