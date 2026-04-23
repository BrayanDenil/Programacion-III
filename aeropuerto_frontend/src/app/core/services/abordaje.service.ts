import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../../environments/environment';
import { Abordaje } from '../models/domain.models';

@Injectable({ providedIn: 'root' })
export class AbordajeService {
  private http = inject(HttpClient);
  private api = `${environment.apiBaseUrl}`;

  registrar(payload: any): Observable<Abordaje> { return this.http.post<Abordaje>(`${this.api}/api/abordaje`, payload); }
  obtenerPorBoleto(idBoleto: number): Observable<Abordaje> { return this.http.get<Abordaje>(`${this.api}/api/abordaje/boleto/${idBoleto}`); }
  listarPorVuelo(idVuelo: number): Observable<Abordaje[]> { return this.http.get<Abordaje[]>(`${this.api}/api/abordaje/vuelo/${idVuelo}`); }
  cerrarVuelo(idVuelo: number): Observable<any> { return this.http.post(`${this.api}/api/abordaje/cerrar-vuelo`, { idVuelo }); }
}
