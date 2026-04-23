import { Component, EventEmitter, Input, OnChanges, Output, SimpleChanges, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { SeatMapItem, SeatMapService } from '../../core/services/seat-map.service';

@Component({
  standalone: true,
  selector: 'app-seat-map',
  imports: [CommonModule],
  templateUrl: './seat-map.component.html',
  styleUrls: ['./seat-map.component.css']
})
export class SeatMapComponent implements OnChanges {
  @Input() idVuelo!: number;
  @Input() idClaseTipo?: number;
  @Input() soloClase = false;

  @Output() seatSelected = new EventEmitter<SeatMapItem>();

  private seatMapService = inject(SeatMapService);

  seats: SeatMapItem[] = [];
  visibleSeats: SeatMapItem[] = [];
  groupedRows: { fila: number; seats: SeatMapItem[] }[] = [];
  selectedSeat: SeatMapItem | null = null;
  loading = false;
  error = '';

  ngOnChanges(changes: SimpleChanges): void {
    if (changes['idVuelo'] && this.idVuelo) {
      this.loadSeatMap();
    }
    if (changes['idClaseTipo'] && this.seats.length) {
      this.applyFilter();
    }
  }

  loadSeatMap(): void {
    this.loading = true;
    this.error = '';

    this.seatMapService.getSeatMap(this.idVuelo).subscribe({
      next: (data) => {
        this.seats = data.map(s => ({ ...s }));
        this.selectedSeat = null;
        this.applyFilter();
        this.loading = false;
      },
      error: () => {
        this.error = 'No se pudo cargar el mapa de asientos';
        this.loading = false;
      }
    });
  }

  applyFilter(): void {
    this.visibleSeats = this.soloClase && this.idClaseTipo
      ? this.seats.filter(s => s.idClaseTipo === this.idClaseTipo)
      : [...this.seats];

    const rows = new Map<number, SeatMapItem[]>();

    this.visibleSeats.forEach(seat => {
      if (!rows.has(seat.fila)) {
        rows.set(seat.fila, []);
      }
      rows.get(seat.fila)!.push(seat);
    });

    this.groupedRows = Array.from(rows.entries())
      .sort((a, b) => a[0] - b[0])
      .map(([fila, seats]) => ({
        fila,
        seats: seats.sort((a, b) => a.columna.localeCompare(b.columna))
      }));
  }

  selectSeat(seat: SeatMapItem): void {
    if (seat.estado !== 'libre') return;

    if (this.selectedSeat) {
      const prev = this.seats.find(s => s.idAsiento === this.selectedSeat!.idAsiento);
      if (prev) prev.estado = 'libre';
    }

    const current = this.seats.find(s => s.idAsiento === seat.idAsiento);
    if (!current) return;

    current.estado = 'seleccionado';
    this.selectedSeat = current;
    this.applyFilter();
    this.seatSelected.emit(current);
  }

  getSeatClass(seat: SeatMapItem): string {
    if (seat.estado === 'vendido') return 'seat sold';
    if (seat.estado === 'reservado') return 'seat reserved';
    if (seat.estado === 'seleccionado') return 'seat selected';
    return 'seat free';
  }
}
