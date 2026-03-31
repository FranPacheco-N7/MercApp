import { ProductoResumenDTO } from "./ProductoDestacadoDTO";
import { UsuarioDestacadoDTO } from "./UsuarioDestacadoDTO";

export interface CategoriaDestacadosDTO {
  perfilesDestacados: UsuarioDestacadoDTO[];
  productosDestacados: ProductoResumenDTO[];
}