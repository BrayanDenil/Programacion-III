import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../../environments/environment';
import { ReporteGeneral } from '../models/domain.models';

@Injectable({ providedIn: 'root' })
export class ReportesService {
  private http = inject(HttpClient);
  private api = `${environment.apiBaseUrl}/api/reportes`;

  general(idVuelo: number): Observable<ReporteGeneral> { return this.http.get<ReporteGeneral>(`${this.api}/general/vuelo/${idVuelo}`); }
  descargarGeneralPdf(idVuelo: number): Observable<Blob> { return this.http.get(`${this.api}/general/vuelo/${idVuelo}/pdf`, { responseType: 'blob' }); }
  descargarIngresosPdf(idVuelo: number): Observable<Blob> { return this.http.get(`${this.api}/ingresos/vuelo/${idVuelo}/pdf`, { responseType: 'blob' }); }
  descargarAbordajePdf(idVuelo: number): Observable<Blob> { return this.http.get(`${this.api}/abordaje/vuelo/${idVuelo}/pdf`, { responseType: 'blob' }); }
  descargarEquipajePdf(idVuelo: number): Observable<Blob> { return this.http.get(`${this.api}/equipaje/vuelo/${idVuelo}/pdf`, { responseType: 'blob' }); }
}
