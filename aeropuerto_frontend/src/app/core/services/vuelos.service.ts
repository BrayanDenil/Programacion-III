import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../../environments/environment';
import { AsientoMapa, Segmento, Tarifa, Vuelo } from '../models/domain.models';

@Injectable({ providedIn: 'root' })
export class VuelosService {
  private http = inject(HttpClient);
  private api = `${environment.apiBaseUrl}`;

  listarVuelos(): Observable<Vuelo[]> { return this.http.get<Vuelo[]>(`${this.api}/api/vuelos`); }
  obtenerVuelo(id: number): Observable<Vuelo> { return this.http.get<Vuelo>(`${this.api}/api/vuelos/${id}`); }
  obtenerTarifas(id: number): Observable<Tarifa[]> { return this.http.get<Tarifa[]>(`${this.api}/api/vuelos/${id}/tarifas`); }
  obtenerSegmentos(id: number): Observable<Segmento[]> { return this.http.get<Segmento[]>(`${this.api}/api/vuelos/${id}/segmentos`); }
  obtenerMapa(id: number): Observable<AsientoMapa[]> { return this.http.get<AsientoMapa[]>(`${this.api}/api/vuelos/${id}/mapa-asientos`); }

  crearAerolinea(payload: { nombre: string }): Observable<any> { return this.http.post(`${this.api}/api/aerolineas`, payload); }
  crearAeropuerto(payload: { nombre: string; ciudad: string; pais: string }): Observable<any> { return this.http.post(`${this.api}/api/aeropuertos`, payload); }
  crearAvion(payload: any): Observable<any> { return this.http.post(`${this.api}/api/aviones`, payload); }
  crearVuelo(payload: any): Observable<any> { return this.http.post(`${this.api}/api/vuelos`, payload); }
  cancelarVuelo(id: number, motivo: string): Observable<any> { return this.http.put(`${this.api}/api/vuelos/${id}/cancelar`, { motivo }); }
}
