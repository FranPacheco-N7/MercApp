export interface UsuarioDTO {
  id: number;
  nick: string;
  nombre: string;
  apellidos: string;
  fotoUrl: string;
  localidad: string;
  valoracionMedia: number;
  cantidadProductos: number;
  fechaRegistro: Date;
}