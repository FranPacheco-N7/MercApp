import { HttpClient, HttpParams } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { ProductoDTO } from 'src/app/models/ProductoDTO';

@Injectable({
  providedIn: 'root',
})
export class ProductoService {

  //private apiUrl = 'http://192.168.1.140:8080/api/productos';
  private apiUrl = 'http://192.168.1.133:8080/api/productos';

  constructor(private http: HttpClient) { }


  //Llamada para realizar busqueda con filtros
    buscarProductos(
    texto?: string,
    min?: number,
    max?: number,
    categoriaId?: number
  ): Observable<ProductoDTO[]> {

    let params = new HttpParams();

    if (texto) params = params.set('texto', texto);
    if (min != null) params = params.set('min', min.toString());
    if (max != null) params = params.set('max', max.toString());
    if (categoriaId != null) params = params.set('categoriaId', categoriaId.toString());

    return this.http.get<ProductoDTO[]>(`${this.apiUrl}/busqueda`, { params });
  }

    getProducto(id: number): Observable<ProductoDTO> {

      return this.http.get<ProductoDTO>(`${this.apiUrl}/${id}`);
    }
    getUltimosProductosUsuario(id: number): Observable<ProductoDTO[]> {

      return this.http.get<ProductoDTO[]>(`${this.apiUrl}/ultimos/${id}`);
    }

    getUltimosProductosCategoria(categoriaId?: number, subcategoriaId?: number): Observable<ProductoDTO[]> {

        let params: any = {};

          if (categoriaId != null && categoriaId !== 0) params.categoriaId = categoriaId;
          if (subcategoriaId != null && subcategoriaId !== 0) { params.subcategoriaId = subcategoriaId;
        }

          return this.http.get<ProductoDTO[]>(
          `${this.apiUrl}/ultimos`,
          { params }
        );
        }

      //return this.http.get<ProductoDTO[]>(`${this.apiUrl}/ultimos/subcategoria/${id}`);


    busquedaFiltros(
      busqueda?: string,
      minimo?: number,
      maximo?:number,
      idCategoria?: number,
      idsubCategoria?: number,
      orden?: string): Observable<ProductoDTO[]> {


       let params = new HttpParams();

      if (busqueda != null) {
      params = params.set('texto', busqueda);
      }

      if (minimo != null) {
      params = params.set('min', minimo);
      }

      if (maximo != null) {
      params = params.set('max', maximo);
      }

      if (idCategoria != null) {
      params = params.set('categoriaId', idCategoria);
      }

      if (idsubCategoria != null) {
      params = params.set('subCategoriaId', idsubCategoria);
      }

      if (orden != null) {
      params = params.set('orden', orden);
      }

      return this.http.get<ProductoDTO[]>(`${this.apiUrl}/busqueda`, { params });
      }

}
