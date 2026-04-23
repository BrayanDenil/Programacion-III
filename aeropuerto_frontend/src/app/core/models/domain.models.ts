export interface Vuelo {
  id: number;
  numeroVuelo: string;
  fechaSalida: string;
  fechaLlegada?: string;
  estado: string;
  equipaje?: boolean;
}

export interface Tarifa {
  id: number;
  precio: number;
  claseTipo?: { id: number; nombre: string };
}

export interface Segmento {
  id: number;
  numeroSegmento: number;
  fechaSalida: string;
  fechaLlegada?: string;
  duracion?: number;
}

export interface AsientoMapa {
  id?: { idAsiento: number; idVuelo: number };
  asiento?: {
    id: number;
    fila: number;
    columna: string;
    codigo: string;
    claseTipo?: { id: number; nombre: string };
    tipoUbicacion?: { id: number; nombre: string };
  };
  estado: string;
  fechaSalida?: string;
}

export interface Reserva {
  id: number;
  idVuelo: number;
  idAsiento: number;
  estado: string;
  idUsuario: number;
  fechaSalida: string;
  fechaExpiracion?: string;
}

export interface Boleto {
  id: number;
  idUsuario: number;
  idVuelo: number;
  estado: string;
  tipoPasajero: string;
  tieneAsiento: boolean;
  precioTotal: number;
  idClaseTipo: number;
  fechaCreacion: string;
  requiereSillaRuedas?: boolean;
  requiereAsistenciaEspecial?: boolean;
  observacionesAsistencia?: string;
}

export interface Pago {
  id: number;
  idBoleto: number;
  monto: number;
  metodo: string;
  estado: string;
  fecha: string;
}

export interface Maleta {
  id: number;
  idBoleto: number;
  peso: number;
  esExtra: boolean;
  costoExtra: number;
}

export interface Abordaje {
  id: number;
  idBoleto: number;
  estado: string;
  fechaAbordaje?: string;
  observacion?: string;
  idUsuarioRegistro?: number;
}

export interface ReporteGeneral {
  ingresos: { idVuelo: number; totalIngresos: number; totalBoletos: number; };
  abordaje: { idVuelo: number; abordados: number; noAbordados: number; };
  equipaje: { idVuelo: number; totalMaletas: number; pesoTotal: number; costoExtraTotal: number; };
  ocupacion: { idVuelo: number; totalBoletos: number; abordados: number; noAbordados: number; };
}
