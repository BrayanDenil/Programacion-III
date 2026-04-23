import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../../environments/environment';
import { Boleto, Reserva } from '../models/domain.models';

@Injectable({ providedIn: 'root' })
export class ReservasService {
  private http = inject(HttpClient);
  private api = `${environment.apiBaseUrl}`;

  listarReservas(): Observable<Reserva[]> { return this.http.get<Reserva[]>(`${this.api}/api/reservas`); }
  crearReserva(payload: any): Observable<Reserva> { return this.http.post<Reserva>(`${this.api}/api/reservas`, payload); }
  confirmarReserva(id: number, payload: any): Observable<Boleto> { return this.http.post<Boleto>(`${this.api}/api/reservas/${id}/confirmar`, payload); }

  listarBoletos(): Observable<Boleto[]> { return this.http.get<Boleto[]>(`${this.api}/api/boletos`); }
  crearBoleto(payload: any): Observable<Boleto> { return this.http.post<Boleto>(`${this.api}/api/boletos`, payload); }
  asignarAsiento(idBoleto: number, payload: any): Observable<any> { return this.http.post(`${this.api}/api/boletos/${idBoleto}/asiento`, payload); }
  asignarAsientoAutomatico(idBoleto: number): Observable<any> { return this.http.post(`${this.api}/api/boletos/${idBoleto}/asiento/automatico`, {}); }
  agregarAsistencia(idBoleto: number, payload: any): Observable<any> { return this.http.post(`${this.api}/api/boletos/${idBoleto}/asistencias`, payload); }
}
