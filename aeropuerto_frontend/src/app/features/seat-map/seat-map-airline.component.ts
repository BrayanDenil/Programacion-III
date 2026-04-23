import { Component, EventEmitter, Input, OnChanges, Output, SimpleChanges } from '@angular/core';
import { CommonModule } from '@angular/common';

export interface SeatMapAirlineItem {
  idAsiento: number;
  fila: number;
  columna: string;
  codigo: string;
  estado: 'libre' | 'bloqueado' | 'reservado' | 'vendido' | 'seleccionado';
  idClaseTipo: number;
  clase: string;
  idTipoUbicacion: number;
  tipoUbicacion: string;
  esSalidaEmergencia?: boolean;
  esAccesible?: boolean;
}

@Component({
  standalone: true,
  selector: 'app-seat-map-airline',
  imports: [CommonModule],
  templateUrl: './seat-map-airline.component.html',
  styleUrls: ['./seat-map-airline.component.css']
})
export class SeatMapAirlineComponent implements OnChanges {
  @Input() seats: SeatMapAirlineItem[] = [];
  @Output() seatSelected = new EventEmitter<SeatMapAirlineItem>();

  rows: { fila: number; left: SeatMapAirlineItem[]; right: SeatMapAirlineItem[] }[] = [];
  selectedSeat: SeatMapAirlineItem | null = null;

  ngOnChanges(changes: SimpleChanges): void {
    if (changes['seats']) this.buildRows();
  }

  buildRows(): void {
    const byRow = new Map<number, SeatMapAirlineItem[]>();

    for (const seat of this.seats) {
      if (!byRow.has(seat.fila)) byRow.set(seat.fila, []);
      byRow.get(seat.fila)!.push(seat);
    }

    this.rows = Array.from(byRow.entries())
      .sort((a, b) => a[0] - b[0])
      .map(([fila, seats]) => {
        const ordered = seats.sort((a, b) => a.columna.localeCompare(b.columna));
        const left = ordered.filter(s => ['A', 'B', 'C'].includes(s.columna));
        const right = ordered.filter(s => ['D', 'E', 'F'].includes(s.columna));
        return { fila, left, right };
      });
  }

  selectSeat(seat: SeatMapAirlineItem): void {
    if (seat.estado !== 'libre') return;

    if (this.selectedSeat) {
      this.selectedSeat.estado = 'libre';
    }

    seat.estado = 'seleccionado';
    this.selectedSeat = seat;
    this.seatSelected.emit(seat);
  }

  getSeatClass(seat: SeatMapAirlineItem): string {
    return 'seat ' + (seat.estado === 'seleccionado' ? 'selected' : seat.estado);
  }
}
