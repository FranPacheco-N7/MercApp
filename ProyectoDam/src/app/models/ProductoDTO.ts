export interface ProductoDTO {
  id: number;
  nombre: string;
  descripcion: string;
  precio: number;
  estado: string;
  comprado: boolean;
  imagenUrl: string;
  stock: number;
  usuarioId: number;
  fechaPublicacion: string;
}