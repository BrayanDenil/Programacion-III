import { Injectable, inject } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from '../../../environments/environment';
import { HttpClient } from '@angular/common/http';

export interface SeatMapItem {
  idAsiento: number;
  fila: number;
  columna: string;
  codigo: string;
  estado: 'libre' | 'reservado' | 'vendido' | 'seleccionado';
  idClaseTipo: number;
  clase: string;
  idTipoUbicacion: number;
  tipoUbicacion: string;
}

@Injectable({ providedIn: 'root' })
export class SeatMapService {
  private http = inject(HttpClient);
  private vuelosApi = environment.apiBaseUrl;
  private reservasApi = environment.apiBaseUrl;

  getSeatMap(idVuelo: number): Observable<SeatMapItem[]> {
    return this.http.get<SeatMapItem[]>(`${this.vuelosApi}/api/vuelos/${idVuelo}/mapa-asientos`);
  }

  assignManualSeat(idBoleto: number, payload: {
    idAsiento: number;
    idVuelo: number;
    idSegmento?: number | null;
    fila: number;
    columna: string;
  }): Observable<any> {
    return this.http.post(`${this.reservasApi}/api/boletos/${idBoleto}/asiento`, payload);
  }

  assignAutomaticSeat(idBoleto: number): Observable<any> {
    return this.http.post(`${this.reservasApi}/api/boletos/${idBoleto}/asiento/automatico`, {});
  }
}
