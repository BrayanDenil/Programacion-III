import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../../environments/environment';
import { Pago } from '../models/domain.models';

@Injectable({ providedIn: 'root' })
export class PagosService {
  private http = inject(HttpClient);
  private api = `${environment.apiBaseUrl}`;

  crearPago(payload: any): Observable<Pago> { return this.http.post<Pago>(`${this.api}/api/pagos`, payload); }
  listarPorBoleto(idBoleto: number): Observable<Pago[]> { return this.http.get<Pago[]>(`${this.api}/api/pagos/boleto/${idBoleto}`); }
  confirmarPago(id: number): Observable<Pago> { return this.http.put<Pago>(`${this.api}/api/pagos/${id}/confirmar`, {}); }
  rechazarPago(id: number): Observable<Pago> { return this.http.put<Pago>(`${this.api}/api/pagos/${id}/rechazar`, {}); }
}
