import { Routes } from '@angular/router';
import { authGuard } from './core/guards/auth.guard';
import { roleGuard } from './core/guards/role.guard';
import { MainLayoutComponent } from './layouts/main-layout.component';
import { HomeComponent } from './features/home/home.component';
import { LoginComponent } from './features/auth/login.component';
import { RegisterComponent } from './features/auth/register.component';
import { DashboardComponent } from './features/dashboard/dashboard.component';
import { VuelosComponent } from './features/vuelos/vuelos.component';
import { VueloDetalleComponent } from './features/vuelos/vuelo-detalle.component';
import { ReservasComponent } from './features/reservas/reservas.component';
import { PagosComponent } from './features/pagos/pagos.component';
import { ReportesComponent } from './features/reportes/reportes.component';
import { VerifyEmailComponent } from './features/auth/verify-email.components';
import { ResendTokenComponent } from './features/auth/resend-token.component';
import { ForgotPasswordComponent } from './features/auth/forgot-password.component';
import { ResetPasswordComponent } from './features/auth/reset-password.components';
import { AdminUsersComponent } from './features/auth/admin-users.component';
import { AdminPanelComponent } from './features/admin/admin-panel.component';

export const routes: Routes = [
  { path: '', component: HomeComponent },
  { path: 'login', component: LoginComponent },
  { path: 'registro', component: RegisterComponent },
  { path: 'verificar', component: VerifyEmailComponent },
  { path: 'reenviar-token', component: ResendTokenComponent },
  { path: 'forgot-password', component: ForgotPasswordComponent },
  { path: 'recuperar-password', component: ResetPasswordComponent },
  {
    path: '',
    component: MainLayoutComponent,
    canActivate: [authGuard],
    children: [
      { path: 'dashboard', component: DashboardComponent },
      { path: 'vuelos', component: VuelosComponent },
      { path: 'vuelos/:id', component: VueloDetalleComponent },
      { path: 'reservas', component: ReservasComponent },
      { path: 'pagos', component: PagosComponent },
      {
        path: 'reportes',
        component: ReportesComponent,
        canActivate: [roleGuard],
        data: { roles: ['SuperAdmin', 'ConsultasAerolinea'] }
      },
      {
        path: 'admin/usuarios',
        component: AdminUsersComponent,
        canActivate: [roleGuard],
        data: { roles: ['SuperAdmin'] }
      },
      {
        path: 'admin/panel',
        component: AdminPanelComponent,
        canActivate: [roleGuard],
        data: { roles: ['SuperAdmin'] }
      }
    ]
  },
  { path: '**', redirectTo: '' }
];

export const appRoutes = routes;