import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../../environments/environment';
import { Maleta } from '../models/domain.models';

@Injectable({ providedIn: 'root' })
export class EquipajeService {
  private http = inject(HttpClient);
  private api = `${environment.apiBaseUrl}`;

  crearMaleta(payload: any): Observable<Maleta> { return this.http.post<Maleta>(`${this.api}/api/equipaje`, payload); }
  listarPorBoleto(idBoleto: number): Observable<Maleta[]> { return this.http.get<Maleta[]>(`${this.api}/api/equipaje/boleto/${idBoleto}`); }
  actualizarMaleta(id: number, payload: any): Observable<Maleta> { return this.http.put<Maleta>(`${this.api}/api/equipaje/${id}`, payload); }
  eliminarMaleta(id: number): Observable<any> { return this.http.delete(`${this.api}/api/equipaje/${id}`); }
}
